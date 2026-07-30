package com.finance.frauddetection.repository;

import com.finance.frauddetection.models.Customer;
import org.springframework.context.annotation.Profile;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
@Profile("JDBC")
public class CustomerRepository implements ICustomerRepository {
    private final JdbcTemplate jdbcTemplate;
    private final RowMapper<Customer> rowMapper = (rs, rowNum) -> new Customer(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("account_number"),
            rs.getString("registered_country")
    );

    public CustomerRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public List<Customer> findAll() {
        return jdbcTemplate.query("SELECT * FROM customer ORDER BY id", rowMapper);
    }

    @Override
    public Customer findById(int id) {
        try {
            return jdbcTemplate.queryForObject("SELECT * FROM customer WHERE id = ?", rowMapper, id);
        } catch (EmptyResultDataAccessException ex) {
            return null;
        }
    }

    @Override
    public int save(Customer customer) {
        String sql = "INSERT INTO customer (name, account_number, registered_country) VALUES (?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, customer.getName());
            ps.setString(2, customer.getAccountNumber());
            ps.setString(3, customer.getRegisteredCountry());
            return ps;
        }, keyHolder);

        Number generatedKey = keyHolder.getKey();
        if (generatedKey != null) {
            return generatedKey.intValue();
        }

        Integer fallbackId = jdbcTemplate.queryForObject("SELECT LAST_INSERT_ID()", Integer.class);
        if (fallbackId != null) {
            return fallbackId;
        }

        throw new IllegalStateException("Customer inserted but generated id was not returned.");
    }

    @Override
    public boolean update(int id, Customer customer) {
        String sql = "UPDATE customer SET name = ?, account_number = ?, registered_country = ? WHERE id = ?";
        int affectedRows = jdbcTemplate.update(sql,
                customer.getName(),
                customer.getAccountNumber(),
                customer.getRegisteredCountry(),
                id);
        return affectedRows > 0;
    }

    @Override
    public boolean deleteById(int id) {
        int affectedRows = jdbcTemplate.update("DELETE FROM customer WHERE id = ?", id);
        return affectedRows > 0;
    }
}