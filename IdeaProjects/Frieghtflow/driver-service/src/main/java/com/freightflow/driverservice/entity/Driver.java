package com.freightflow.driverservice.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="drivers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Driver {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String truckType;
    private Boolean availability;
    private Double rating;

}
