package mvc.hotel.DAO;

import mvc.hotel.models.Quest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class QuestDAO {
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public QuestDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Quest> index() {
        return jdbcTemplate.query("SELECT * FROM guests",
                new BeanPropertyRowMapper<>(Quest.class));
    }

    public Quest show(int id) {
        return jdbcTemplate.query("SELECT * FROM guests WHERE id = ?",
                new Object[]{id},
                new BeanPropertyRowMapper<>(Quest.class)).stream().findAny().orElse(null);
    }

    public void save(Quest quest) {
        jdbcTemplate.update("INSERT INTO guests(full_name, passport_data, phone) VALUES (?, ?, ?)",
                quest.getFullName(), quest.getPassportData(), quest.getPhone());
    }

    public void update(int id, Quest updatedQuest) {
        jdbcTemplate.update("UPDATE guests SET full_name=?, passport_data=?, phone=? WHERE id=?",
                updatedQuest.getFullName(), updatedQuest.getPassportData(), updatedQuest.getPhone(), id);
    }

    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM guests WHERE id=?", id);
    }
}