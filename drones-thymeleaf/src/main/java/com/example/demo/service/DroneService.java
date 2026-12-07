package com.example.demo.service;
import com.example.demo.model.Drones;
import org.springframework.jdbc.core.BeanPropertyRowMapper;//из табл в код
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DroneService {
    private final JdbcTemplate jdbcTemplate;

    public DroneService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Drones> show() {
        String sql = "SELECT * FROM drones";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Drones.class));
    }

    public Drones find(int id) {
        String sql = "SELECT * FROM drones WHERE id = ?";
        List<Drones> result = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Drones.class), id);
        if (result.isEmpty()) {
            return null;
        }
        return result.get(0);
    }


    public void add(Drones d) {
        String sql = "INSERT INTO drones (name, color, speed, weight) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql, d.getName(), d.getColor(), d.getSpeed(), d.getWeight());
    }

    public Drones update(int id, Drones d) {
        String sql = "UPDATE drones SET name = ?, color = ?, speed = ?, weight = ? WHERE id = ?";
        jdbcTemplate.update(sql, d.getName(), d.getColor(), d.getSpeed(), d.getWeight(), id);
        return find(id);
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM drones WHERE id = ?";
        return jdbcTemplate.update(sql, id) > 0;
    }
}
