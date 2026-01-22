package com.example.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments",schema="public")
@NoArgsConstructor
@EqualsAndHashCode
@Setter
@Getter
@AllArgsConstructor
public class PaymentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    Long paymentId;

    @Column
    BigDecimal amount;

    @Column
    String status;

    @Column(name="created_at")
    LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;



}
