package com.saas.rocha.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tb_usage_record")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsageRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "consumer_id")
    private Long consumerId;

    @Column(name = "api_product_id")
    private Long apiProductId;

    @Column(name = "latency")
    private Long latencyMs;

    @Column(name = "http_status")
    private String httpStatus;
}
