# AI Companion - One-to-One Mentor

An AI-powered video call mentoring platform with speech recognition and text-to-speech capabilities. Features personalized AI mentors for corporate employees and students with support for English (India) and Hindi (India).

## Features

- **Dual Personality Modes**: Corporate mentor and Student mentor with tailored responses
- **Gender-Specific Mentors**: Male and female mentor options with matching voices
- **Bilingual Support**: English (India) and Hindi (India) with dynamic language switching
- **Speech Integration**: Web Speech API for voice input/output with Indian accent
- **Real-time AI Chat**: Powered by Groq API (Llama 3.1 8B)
- **Call Scheduling**: Schedule future mentoring sessions
- **10-Minute Sessions**: Timed video call interface
- **Responsive Design**: Mobile-friendly UI with glassmorphism effects

## Tech Stack

**Backend:**
- FastAPI
- Groq API (Llama 3.1 8B Instant)
- Python 3.8+

**Frontend:**
- HTML5, CSS3, JavaScript
- Web Speech API
- LocalStorage for session management

## Project Structure

```
ai-companion-backend/
├── backend/
│   ├── app/
│   │   ├── main.py           # FastAPI server
│   │   ├── personalities.py  # AI personality configurations
│   │   └── config.py         # Groq API settings
│   └── requirements.txt
├── Frontend/
│   ├── index.html            # Profile selection page
│   ├── call.html             # Video call interface
│   ├── Logo.png
│   ├── Bot1.jpg              # Male mentor background
│   ├── Bot2.jpg              # Female mentor background
│   └── micicon.png
└── README.md
```

## Setup

### Prerequisites

- Python 3.8+
- Groq API Key ([Get it here](https://console.groq.com))

### Installation

1. **Clone the repository**
```bash
git clone <repository-url>
cd ai-companion-backend
```

2. **Set up Backend**
```bash
cd backend
pip install -r requirements.txt
```

3. **Configure API Key**

Create a `.env` file in the `backend` folder:
```
GROQ_API_KEY=your_groq_api_key_here
```

Or set it as an environment variable:
```bash
# Windows
set GROQ_API_KEY=your_groq_api_key_here

# Mac/Linux
export GROQ_API_KEY=your_groq_api_key_here
```

### Running the Application

**Option 1: Manual Start**

Terminal 1 - Start Backend:
```bash
cd backend
uvicorn app.main:app --reload
```

Terminal 2 - Start Frontend:
```bash
cd Frontend
python -m http.server 3000
```

Open browser: `http://localhost:3000`

**Option 2: Automated Start (Windows)**

Double-click `start.bat` in the root folder

**Option 3: Automated Start (Mac/Linux)**

```bash
chmod +x start.sh
./start.sh
```

## Usage

1. **Select Profile**: Choose between Corporate Employee or Student
2. **Choose Mentor Gender**: Select Male or Female mentor
3. **Start Call**: Begin immediately or schedule for later
4. **Video Call Interface**:
   - Click mic icon or text input to communicate
   - Switch language using dropdown (English/Hindi)
   - 10-minute timer tracks session duration
   - End call button to finish session

## API Endpoints

### POST /chat
Send messages to AI mentor

**Request:**
```json
{
  "session_id": "unique-session-id",
  "message": "user message",
  "mode": "corporate" | "student"
}
```

**Response:**
```json
{
  "response": "AI mentor response"
}
```

## Configuration

**Backend Settings** (`backend/app/config.py`):
- `MODEL_NAME`: "llama-3.1-8b-instant"
- `MAX_TOKENS`: 180
- `TEMPERATURE`: 0.7

**Voice Settings** (Frontend):
- Male voices: Pitch 0.6-0.8
- Female voices: Pitch 1.05-1.2
- Languages: en-IN, hi-IN

## Browser Compatibility

- Chrome/Edge: Full support
- Firefox: Limited voice options
- Safari: Partial support

**Note**: Web Speech API requires HTTPS in production or localhost for development.

## License

MIT License

## Contributing

Pull requests are welcome. For major changes, please open an issue first.
