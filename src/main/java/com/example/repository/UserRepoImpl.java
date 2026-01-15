package com.example.repository;


import com.example.exceptions.PaymentErrorEnum;
import com.example.exceptions.PaymentException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;


@Repository
public class UserRepoImpl implements UserRepo {
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public UserRepoImpl(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void updateBalance(Integer userId,Integer amount) {
        String checkUserQuery = "SELECT EXISTS(SELECT 1 FROM public.users WHERE id = ?)";
        Boolean userExists = jdbcTemplate.queryForObject(checkUserQuery, Boolean.class, userId);
        if (!Boolean.TRUE.equals(userExists)) {
            throw new PaymentException(PaymentErrorEnum.NO_SUCH_USER);
        }
        String updateQuery = """
        UPDATE public.users
        SET balance = balance - ?
        WHERE id = ? AND balance >= ?
       """;
        Integer rowsAffected = jdbcTemplate.update(updateQuery, amount, userId, amount);
        if (rowsAffected == 0) {
            throw new PaymentException(PaymentErrorEnum.INSUFFICIENT_BALANCE);
        }
    }
}
