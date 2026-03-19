from fastapi import FastAPI
from fastapi.middleware.cors import CORSMiddleware
from pydantic import BaseModel

from app.config import client, MODEL_NAME, MAX_TOKENS, TEMPERATURE
from app.personalities import PERSONALITY_MODES
from app.memory import get_session_memory, add_message

app = FastAPI()

app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)


class ChatRequest(BaseModel):
    session_id: str
    message: str
    mode: str


@app.get("/")
def home():
    return {"status": "AI Companion Backend Running"}


@app.post("/chat")
def chat(request: ChatRequest):
    session_id = request.session_id
    user_message = request.message.strip()
    mode = request.mode

    if not user_message:
        return {"response": "Please enter a valid message."}

    if mode not in PERSONALITY_MODES:
        return {"response": "Invalid personality mode selected."}

    
    add_message(session_id, "user", user_message)

    system_prompt = {
        "role": "system",
        "content": PERSONALITY_MODES[mode]
    }

    try:
        response = client.chat.completions.create(
            model=MODEL_NAME,
            messages=[system_prompt] + get_session_memory(session_id),
            max_tokens=MAX_TOKENS,
            temperature=TEMPERATURE
        )

        ai_reply = response.choices[0].message.content.strip()

        
        add_message(session_id, "assistant", ai_reply)

        return {"response": ai_reply}

    except Exception:
        return {"response": "Server is busy. Try again shortly."}