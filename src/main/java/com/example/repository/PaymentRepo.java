package com.example.repository;

import com.example.entity.PaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface PaymentRepo extends JpaRepository<PaymentEntity,Long>{


    @Query(value = "SELECT * FROM payments WHERE user_id = :userId", nativeQuery = true)
    List<PaymentEntity> findPaymentsByUserId(@Param("userId") Long userId);

}
