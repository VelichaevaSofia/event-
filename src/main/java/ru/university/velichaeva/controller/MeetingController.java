package ru.university.velichaeva.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.university.velichaeva.api.CreateMeetingRequest;
import ru.university.velichaeva.api.UpdateMeetingRequest;
import ru.university.velichaeva.model.Meeting;
import ru.university.velichaeva.service.MeetingService;
import ru.university.velichaeva.exception.EventNotFoundException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/meetings")
public class MeetingController {

    private final MeetingService meetingService;

    public MeetingController(MeetingService meetingService) {
        this.meetingService = meetingService;
    }

    @GetMapping("/all")
    public List<Meeting> getAll() {
        return meetingService.getAll();
    }

    @GetMapping("/{id}")
    public Meeting getById(@PathVariable("id") UUID id) {
        return meetingService.getById(id)
                .orElseThrow(() -> new EventNotFoundException(id));
    }

    @PostMapping
    public Meeting create(@RequestBody CreateMeetingRequest request) {
        return meetingService.create(request);
    }

    @PutMapping("/{id}")
    public Meeting update(@PathVariable("id") UUID id, @RequestBody UpdateMeetingRequest request) {
        return meetingService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable("id") UUID id) {
        meetingService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}