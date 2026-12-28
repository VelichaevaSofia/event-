package ru.university.velichaeva.repository;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import ru.university.velichaeva.model.Meeting;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Repository
public class MeetingDatabaseRepository implements MeetingRepository {

    private final NamedParameterJdbcTemplate jdbcTemplate;

    public MeetingDatabaseRepository(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Meeting> rowMapper = (rs, rowNum) -> new Meeting(
            rs.getObject("id", UUID.class),
            rs.getDate("meeting_date").toLocalDate(),
            rs.getString("interlocutor"),
            rs.getTime("start_time").toLocalTime(),
            rs.getString("description")
    );

    @Override
    public List<Meeting> list() {
        var sql = """
                SELECT id, interlocutor, meeting_date, start_time, description
                FROM meetings
                """;

        return jdbcTemplate.query(sql, rowMapper);
    }

    @Override
    public Meeting create(Meeting meeting) {
        var sql = """
                INSERT INTO meetings (id, interlocutor, meeting_date, start_time, description)
                VALUES (:id::UUID, :interlocutor, :meeting_date, :start_time, :description)
                """;

        var params = Map.of(
                "id", meeting.getId(),
                "interlocutor", meeting.getInterlocutor(),
                "meeting_date", meeting.getDate(),
                "start_time", meeting.getStartTime(),
                "description", meeting.getDescription()
        );
        jdbcTemplate.update(sql, params);
        return meeting;
    }

    @Override
    public Meeting update(Meeting meeting) {
        var sql = """
                UPDATE meetings
                SET interlocutor = :interlocutor, meeting_date = :meeting_date,
                    start_time = :start_time, description = :description
                WHERE id = :id::UUID
                """;

        var params = Map.of(
                "id", meeting.getId(),
                "interlocutor", meeting.getInterlocutor(),
                "meeting_date", meeting.getDate(),
                "start_time", meeting.getStartTime(),
                "description", meeting.getDescription()
        );
        jdbcTemplate.update(sql, params);
        return meeting;
    }

    @Override
    public boolean delete(UUID id) {
        var sql = """
                DELETE FROM meetings
                WHERE id = :id::UUID
                """;

        var rows = jdbcTemplate.update(sql, Map.of("id", id));
        return rows > 0;
    }

    @Override
    public Optional<Meeting> getById(UUID id) {
        var sql = """
                SELECT id, interlocutor, meeting_date, start_time, description
                FROM meetings
                WHERE id = :id::UUID
                """;

        return jdbcTemplate.query(sql, Map.of("id", id), rowMapper)
                .stream().findAny();
    }
}