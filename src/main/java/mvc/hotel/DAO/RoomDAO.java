package mvc.hotel.DAO;

import mvc.hotel.models.Room;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RoomDAO {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public RoomDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Room> index() {
        return jdbcTemplate.query("SELECT * FROM rooms",
                new BeanPropertyRowMapper<>(Room.class));
    }


    public Room show(int id) {
        return jdbcTemplate.query("SELECT * FROM rooms WHERE id = ?",
                new Object[]{id},
                new BeanPropertyRowMapper<>(Room.class)).stream().findAny().orElse(null);
    }


    public void save(Room room) {
        jdbcTemplate.update("INSERT INTO rooms(hotel_id, number, description, seats, price_per_day, under_repair) VALUES (?, ?, ?, ?, ?, ?)",
                room.getHotelId(),
                room.getNumber(),
                room.getDescription(),
                room.getSeats(),
                room.getPricePerDay(),
                room.isUnderRepair());
    }


    public void update(int id, Room updatedRoom) {
        jdbcTemplate.update("UPDATE rooms SET hotel_id=?, number=?, description=?, seats=?, price_per_day=?, under_repair=? WHERE id=?",
                updatedRoom.getHotelId(),
                updatedRoom.getNumber(),
                updatedRoom.getDescription(),
                updatedRoom.getSeats(),
                updatedRoom.getPricePerDay(),
                updatedRoom.isUnderRepair(),
                id);
    }


    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM rooms WHERE id=?", id);
    }

    // Метод для получения свободных номеров на дату
    public List<Room> getFreeRoomsOnDate(String date) {
        String sql = "SELECT * FROM rooms r " +
                "WHERE r.under_repair = false " +
                "AND r.id NOT IN (" +
                "    SELECT room_id FROM bookings " +
                "    WHERE ?::DATE BETWEEN check_in_date AND check_out_date" +
                ")";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Room.class), date);
    }
}