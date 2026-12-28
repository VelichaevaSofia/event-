package ru.university.velichaeva.service;

import org.springframework.stereotype.Service;
import ru.university.velichaeva.api.CreateMeetingRequest;
import ru.university.velichaeva.api.UpdateMeetingRequest;
import ru.university.velichaeva.exception.EventNotFoundException;
import ru.university.velichaeva.exception.InterlocutorEmptyException;
import ru.university.velichaeva.model.Meeting;
import ru.university.velichaeva.repository.MeetingRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class MeetingService {

    private final MeetingRepository repo;

    public MeetingService(MeetingRepository repo) {
        this.repo = repo;
    }

    public Meeting create(CreateMeetingRequest request) {
        if (request.getInterlocutor().isBlank()) {
            throw new InterlocutorEmptyException();
        }

        var id = UUID.randomUUID();
        var meeting = new Meeting(
                id,
                request.getDate(),
                request.getInterlocutor(),
                request.getStartTime(),
                request.getDescription()
        );

        return repo.create(meeting);
    }

    public Meeting update(UUID id, UpdateMeetingRequest request) {
        if (request.getInterlocutor().isBlank()) {
            throw new InterlocutorEmptyException();
        }

        return repo.getById(id)
                .map(meeting -> {
                    var updated = new Meeting(
                            id,
                            request.getDate(),
                            request.getInterlocutor(),
                            request.getStartTime(),
                            request.getDescription()
                    );
                    return repo.update(updated);
                })
                .orElseThrow(() -> new EventNotFoundException(id));
    }

    public void deleteById(UUID id) {
        repo.getById(id)
                .map(meeting -> repo.delete(id))
                .orElseThrow(() -> new EventNotFoundException(id));
    }

    public Optional<Meeting> getById(UUID id) {
        return repo.getById(id);
    }

    public List<Meeting> getAll() {
        return repo.list();
    }
}