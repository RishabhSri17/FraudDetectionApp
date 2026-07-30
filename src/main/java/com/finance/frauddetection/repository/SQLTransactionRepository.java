package com.finance.frauddetection.repository;
import com.finance.frauddetection.models.Transaction;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.ZoneOffset;
import java.util.List;

@Repository
@Profile("JDBC") // This repository will be used when the "JDBC" profile is active)
public class SQLTransactionRepository implements ITransactionRepository {

    private final JdbcTemplate jdbcTemplate;
    private final RowMapper<Transaction> rowMapper = (rs, rowNum) -> new Transaction(
            rs.getInt("id"),
            rs.getInt("customer_id"),
            rs.getBigDecimal("amount"),
            rs.getString("txn_Country"),
            rs.getTimestamp("txn_timestamp").toInstant().atOffset(ZoneOffset.UTC),
            rs.getString("status")
    );

    public SQLTransactionRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Transaction> findAll() {
        // Implement SQL logic to retrieve all transactions
        return  jdbcTemplate.query("SELECT * FROM transactions ORDER BY txn_timestamp DESC",rowMapper);
    }

    @Override
    public Transaction findById(int id) {
        // Implement SQL logic to retrieve a transaction by ID
        return jdbcTemplate.queryForObject("SELECT * FROM transactions WHERE id = ?", rowMapper, id);
    }

    @Override
    public int save(Transaction transaction) {
        // Implement SQL logic to save a transaction and return its ID
        String sql = "INSERT INTO transactions (customer_id, amount, txn_Country, txn_timestamp, status) VALUES (?, ?, ?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder(); //Just place a holder to get the generated key after insert
        jdbcTemplate.update(connection ->{
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, transaction.getCustomerId());
            ps.setBigDecimal(2, transaction.getAmount());
            ps.setString(3, transaction.getTxnCountry());
            ps.setTimestamp(4, Timestamp.from(transaction.getTxnTimestamp().toInstant()));
            ps.setString(5, transaction.getStatus());
            return ps;
        }, keyHolder);

        Number generatedKey = keyHolder.getKey();
        if (generatedKey != null) {
            return generatedKey.intValue();
        }

        // Fallback for drivers/configs that do not populate GeneratedKeyHolder reliably.
        Integer fallbackId = jdbcTemplate.queryForObject("SELECT LAST_INSERT_ID()", Integer.class);
        if (fallbackId != null) {
            return fallbackId;
        }

        throw new IllegalStateException("Transaction inserted but generated id was not returned.");
    }

    @Override
    public void updateStatus(int id, String status) {
        // Implement SQL logic to update the status of a transaction by ID
        String sql = "UPDATE transactions SET status = ? WHERE id = ?";
        jdbcTemplate.update(sql, status, id);
    }
}
