package mvc.hotel.DAO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import mvc.hotel.models.Hotel;

import java.util.List;

@Component
public class HotelDAO {
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public HotelDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Hotel> index() {
        return jdbcTemplate.query("SELECT * FROM hotels",
                new BeanPropertyRowMapper<>(Hotel.class));
    }

    public Hotel show(int id) {
        return jdbcTemplate.query("SELECT * FROM hotels WHERE id = ?",
                new Object[]{id},
                new BeanPropertyRowMapper<>(Hotel.class)).stream().findAny().orElse(null);
    }

    public void save(Hotel hotel) {
        jdbcTemplate.update("INSERT INTO hotels(name, inn, address, director) VALUES (?, ?, ?, ?)",
                hotel.getName(), hotel.getInn(), hotel.getAddress(), hotel.getDirector());
    }

    public void update(int id, Hotel updatedHotel) {
        jdbcTemplate.update("UPDATE hotels SET name=?, inn=?, address=?, director=? WHERE id=?",
                updatedHotel.getName(), updatedHotel.getInn(), updatedHotel.getAddress(),
                updatedHotel.getDirector(), id);
    }

    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM hotels WHERE id=?", id);
    }
}