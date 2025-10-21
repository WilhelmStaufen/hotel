package mvc.hotel.DAO;

import mvc.hotel.models.Staff;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StaffDAO {
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public StaffDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Staff> index() {
        return jdbcTemplate.query("SELECT * FROM staff",
                new BeanPropertyRowMapper<>(Staff.class));
    }

    public Staff show(int id) {
        return jdbcTemplate.query("SELECT * FROM staff WHERE id = ?",
                new Object[]{id},
                new BeanPropertyRowMapper<>(Staff.class)).stream().findAny().orElse(null);
    }

    public void save(Staff staff) {
        jdbcTemplate.update("INSERT INTO staff(hotel_id, position_id, inn, full_name) VALUES (?, ?, ?, ?)",
                staff.getHotelId(), staff.getPositionId(), staff.getInn(), staff.getFullName());
    }

    public void update(int id, Staff updatedStaff) {
        jdbcTemplate.update("UPDATE staff SET hotel_id=?, position_id=?, inn=?, full_name=? WHERE id=?",
                updatedStaff.getHotelId(), updatedStaff.getPositionId(),
                updatedStaff.getInn(), updatedStaff.getFullName(), id);
    }

    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM staff WHERE id=?", id);
    }
}
