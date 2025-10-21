package mvc.hotel.DAO;

import mvc.hotel.models.Position;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PositionDAO {
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public PositionDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Position> index() {
        return jdbcTemplate.query("SELECT * FROM positions",
                new BeanPropertyRowMapper<>(Position.class));
    }

    public Position show(int id) {
        return jdbcTemplate.query("SELECT * FROM positions WHERE id = ?",
                new Object[]{id},
                new BeanPropertyRowMapper<>(Position.class)).stream().findAny().orElse(null);
    }

    public void save(Position position) {
        jdbcTemplate.update("INSERT INTO positions(title) VALUES (?)",
                position.getTitle());
    }

    public void update(int id, Position updatedPosition) {
        jdbcTemplate.update("UPDATE positions SET title = ? WHERE id = ?",
                updatedPosition.getTitle(), id);
    }

    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM positions WHERE id = ?", id);
    }
}