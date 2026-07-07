package com.freightflow.tracking_service.entity;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name="tracking")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Tracking {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private Long shipmentId;
    private String location;
    private String status;
    
}