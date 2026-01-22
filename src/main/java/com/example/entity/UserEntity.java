package com.example.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "users",schema="public")
@NoArgsConstructor
@EqualsAndHashCode
@Setter
@Getter
@AllArgsConstructor
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    Long Id;


    @Column(name="full_name")
    String fullName;

    @Column
    BigDecimal balance;

    @OneToMany(mappedBy = "user")
    private List<PaymentEntity> paymentEntities;

}
