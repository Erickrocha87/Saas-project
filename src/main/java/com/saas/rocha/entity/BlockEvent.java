package com.saas.rocha.entity;

import com.saas.rocha.enums.ReasonBlock;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "tb_block_event")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BlockEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column
    private Long consumerId;

    @Column
    private Long apiProductId;

    @Column
    @Enumerated(EnumType.STRING)
    private ReasonBlock reason;

    @Column
    @CreationTimestamp
    private LocalDateTime createdAt;
}
