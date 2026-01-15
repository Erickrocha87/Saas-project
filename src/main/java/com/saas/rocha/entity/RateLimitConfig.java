package com.saas.rocha.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tb_rate_limit")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RateLimitConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String consumerId; //verificar

    @Column
    private Long requestLimit;

    @Column
    private String burstLimit;

    @Column
    private boolean blockOnLimit;
}
