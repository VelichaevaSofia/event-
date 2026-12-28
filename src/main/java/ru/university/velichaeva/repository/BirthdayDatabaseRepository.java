package ru.university.velichaeva.repository;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import ru.university.velichaeva.model.Birthday;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Repository
public class BirthdayDatabaseRepository implements BirthdayRepository {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public BirthdayDatabaseRepository(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Birthday> rowMapper = (rs, rowNum) -> new Birthday(
            rs.getObject("id", UUID.class),
            rs.getDate("birth_date").toLocalDate(),
            rs.getString("name"),
            rs.getTime("hour_birth").toLocalTime(),
            rs.getString("gift"),
            rs.getString("description")
    );

    @Override
    public List<Birthday> list() {
        var sql = """
                SELECT id, name, birth_date, hour_birth, gift, description
                FROM birthdays
                """;

        return jdbcTemplate.query(sql, rowMapper);
    }

    @Override
    public Birthday create(Birthday birthday) {
        var sql = """
                INSERT INTO birthdays (id, name, birth_date, hour_birth, gift, description)
                VALUES (:id::UUID, :name, :birth_date, :hour_birth, :gift, :description)
                """;

        var params = Map.of(
                "id", birthday.getId(),
                "name", birthday.getName(),
                "birth_date", birthday.getDate(),
                "hour_birth", birthday.getHourBirth(),
                "gift", birthday.getGift(),
                "description", birthday.getDescription()
        );
        jdbcTemplate.update(sql, params);
        return birthday;
    }

    @Override
    public Birthday update(Birthday birthday) {
        var sql = """
                UPDATE birthdays
                SET name = :name, birth_date = :birth_date, hour_birth = :hour_birth,
                    gift = :gift, description = :description
                WHERE id = :id::UUID
                """;

        var params = Map.of(
                "id", birthday.getId(),
                "name", birthday.getName(),
                "birth_date", birthday.getDate(),
                "hour_birth", birthday.getHourBirth(),
                "gift", birthday.getGift(),
                "description", birthday.getDescription()
        );
        jdbcTemplate.update(sql, params);
        return birthday;
    }

    @Override
    public boolean delete(UUID id) {
        var sql = """
                DELETE FROM birthdays
                WHERE id = :id::UUID
                """;

        var rows = jdbcTemplate.update(sql, Map.of("id", id));
        return rows > 0;
    }

    @Override
    public Optional<Birthday> getById(UUID id) {
        var sql = """
                SELECT id, name, birth_date, hour_birth, gift, description
                FROM birthdays
                WHERE id = :id::UUID
                """;

        return jdbcTemplate.query(sql, Map.of("id", id), rowMapper)
                .stream().findAny();
    }
}