package mvc.hotel.DAO;

import mvc.hotel.models.Booking;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class BookingDAO {
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public BookingDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Booking> index() {
        return jdbcTemplate.query("SELECT * FROM bookings",
                new BeanPropertyRowMapper<>(Booking.class));
    }

    public Booking show(int id) {
        return jdbcTemplate.query("SELECT * FROM bookings WHERE id = ?",
                new Object[]{id},
                new BeanPropertyRowMapper<>(Booking.class)).stream().findAny().orElse(null);
    }

    public void save(Booking booking) {
        jdbcTemplate.update("INSERT INTO bookings(room_id, guest_id, check_in_date, check_out_date, advance) VALUES (?, ?, ?, ?, ?)",
                booking.getRoomId(), booking.getGuestId(), booking.getCheckInDate(),
                booking.getCheckOutDate(), booking.getAdvance());
    }

    public void update(int id, Booking updatedBooking) {
        jdbcTemplate.update("UPDATE bookings SET room_id=?, guest_id=?, check_in_date=?, check_out_date=?, advance=? WHERE id=?",
                updatedBooking.getRoomId(), updatedBooking.getGuestId(), updatedBooking.getCheckInDate(),
                updatedBooking.getCheckOutDate(), updatedBooking.getAdvance(), id);
    }

    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM bookings WHERE id=?", id);
    }

    // Статистика бронирований по месяцам
    public List<Map<String, Object>> getBookingStatistics(String startDate, String endDate) {
        String sql = "SELECT \n" +
                "    EXTRACT(YEAR FROM check_in_date) as year,\n" +
                "    EXTRACT(MONTH FROM check_in_date) as month,\n" +
                "    COUNT(*) as booking_count,\n" +
                "    COALESCE(SUM(advance), 0) as total_advance,\n" +
                "    AVG(advance) as average_advance\n" +
                "FROM bookings \n" +
                "WHERE check_in_date BETWEEN ?::DATE AND ?::DATE\n" +
                "GROUP BY EXTRACT(YEAR FROM check_in_date), EXTRACT(MONTH FROM check_in_date)\n" +
                "ORDER BY year, month";

        return jdbcTemplate.queryForList(sql, startDate, endDate);
    }

    public List<Map<String, Object>> getTopGuests() {
        String sql = "SELECT g.full_name, COUNT(b.id) as booking_count, SUM(b.advance) as total_advance " +
                "FROM guests g " +
                "JOIN bookings b ON g.id = b.guest_id " +
                "GROUP BY g.id, g.full_name " +
                "ORDER BY booking_count DESC";
        return jdbcTemplate.queryForList(sql);
    }


}