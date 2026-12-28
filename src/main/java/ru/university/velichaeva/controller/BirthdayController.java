package ru.university.velichaeva.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.university.velichaeva.api.CreateBirthdayRequest;
import ru.university.velichaeva.api.UpdateBirthdayRequest;
import ru.university.velichaeva.model.Birthday;
import ru.university.velichaeva.service.BirthdayService;
import ru.university.velichaeva.exception.EventNotFoundException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/birthdays")
public class BirthdayController {

    private final BirthdayService birthdayService;

    public BirthdayController(BirthdayService birthdayService) {
        this.birthdayService = birthdayService;
    }

    @GetMapping("/all")
    public List<Birthday> getAll() {
        return birthdayService.getAll();
    }

    @GetMapping("/{id}")
    public Birthday getById(@PathVariable("id") UUID id) {
        return birthdayService.getById(id)
                .orElseThrow(() -> new EventNotFoundException(id));
    }

    @PostMapping
    public Birthday create(@RequestBody CreateBirthdayRequest request) {
        return birthdayService.create(request);
    }

    @PutMapping("/{id}")
    public Birthday update(@PathVariable("id") UUID id, @RequestBody UpdateBirthdayRequest request) {
        return birthdayService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable("id") UUID id) {
        birthdayService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}