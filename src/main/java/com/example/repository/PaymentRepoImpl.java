package com.example.repository;
import com.example.entity.PaymentEntity;
import com.example.exceptions.PaymentErrorEnum;
import com.example.exceptions.PaymentException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class PaymentRepoImpl implements PaymentRepo {
    private final JdbcTemplate jdbcTemplate;

    RowMapper<PaymentEntity> paymentRowMapper = (resultSet, rowNum) -> {
        Integer id = resultSet.getInt("id");
        Integer user_id = resultSet.getInt("user_id");
        Integer amount = resultSet.getInt("amount");
        String status = resultSet.getString("status");
        String createdAt = resultSet.getString("created_at");
        return new PaymentEntity(id,user_id,amount,status,createdAt);
    };


    @Autowired
    public PaymentRepoImpl(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public int initializePayment(Integer userId, Integer amount) {
        String query1 = """
                INSERT INTO public.payments (user_id, amount, status, created_at)
                VALUES (?, ?, 'PENDING', NOW())
                RETURNING id
        """;
        return jdbcTemplate.queryForObject(query1,Integer.class, userId,amount);

    }


    @Override
    public void finalizePayment(Integer paymentId) {
        String query = """
            UPDATE public.payments
            SET status = 'SUCCESS'
            WHERE id = ?
            """;
        Integer rowsAffected = jdbcTemplate.update(query, paymentId);
    }


    @Override
    public List<PaymentEntity> getPayments() {

        String query = """
                SELECT * FROM public.payments
                ORDER BY created_at DESC
                """;
        return jdbcTemplate.query(query,paymentRowMapper);
    }

    @Override
    public List<PaymentEntity> getPaymentsByUserId(Integer userId) {
        String checkUserQuery = "SELECT EXISTS(SELECT 1 FROM public.users WHERE id = ?)";
        Boolean userExists = jdbcTemplate.queryForObject(checkUserQuery, Boolean.class, userId);
        if (!Boolean.TRUE.equals(userExists)) {
            throw new PaymentException(PaymentErrorEnum.NO_SUCH_USER);
        }
        String query = """
                SELECT p.user_id,p.id,p.amount,p.status,p.created_at FROM public.payments AS p
                JOIN public.users u on u.id = p.user_id
                WHERE user_id = ?
                ORDER BY created_at DESC
                """;
        return jdbcTemplate.query(query,paymentRowMapper,userId);
    }

    @Override
    public Optional<PaymentEntity> getPaymentByPaymentId(Integer paymentId) {
        String query = """
                SELECT * FROM public.payments
                WHERE id = ?
                ORDER BY created_at DESC
                """;
        var selected_payments = jdbcTemplate.query(query,paymentRowMapper,paymentId);
        return selected_payments.stream().findFirst();
    }
}
