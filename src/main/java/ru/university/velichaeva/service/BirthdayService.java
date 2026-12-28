package ru.university.velichaeva.service;

import org.springframework.stereotype.Service;
import ru.university.velichaeva.api.CreateBirthdayRequest;
import ru.university.velichaeva.api.UpdateBirthdayRequest;
import ru.university.velichaeva.exception.EventNotFoundException;
import ru.university.velichaeva.exception.NameEmptyException;
import ru.university.velichaeva.model.Birthday;
import ru.university.velichaeva.repository.BirthdayRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class BirthdayService {

    private final BirthdayRepository repo;

    public BirthdayService(BirthdayRepository repo) {
        this.repo = repo;
    }

    public Birthday create(CreateBirthdayRequest request) {
        if (request.getName().isBlank()) {
            throw new NameEmptyException();
        }

        var id = UUID.randomUUID();
        var birthday = new Birthday(
                id,
                request.getDate(),
                request.getName(),
                request.getHourBirth(),
                request.getGift(),
                request.getDescription()
        );

        return repo.create(birthday);
    }

    public Birthday update(UUID id, UpdateBirthdayRequest request) {
        if (request.getName().isBlank()) {
            throw new NameEmptyException();
        }

        return repo.getById(id)
                .map(birthday -> {
                    var updated = new Birthday(
                            id,
                            request.getDate(),
                            request.getName(),
                            request.getHourBirth(),
                            request.getGift(),
                            request.getDescription()
                    );
                    return repo.update(updated);
                })
                .orElseThrow(() -> new EventNotFoundException(id));
    }

    public void deleteById(UUID id) {
        repo.getById(id)
                .map(birthday -> repo.delete(id))
                .orElseThrow(() -> new EventNotFoundException(id));
    }

    public Optional<Birthday> getById(UUID id) {
        return repo.getById(id);
    }

    public List<Birthday> getAll() {
        return repo.list();
    }
}