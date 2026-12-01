package ru.practicum.controller.event;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import ru.practicum.dto.event.EventForInitiatorDto;
import ru.practicum.dto.event.EventFullDto;
import ru.practicum.dto.event.NewEventDto;
import ru.practicum.dto.event.UpdateEventUserRequest;
import ru.practicum.service.event.EventService;

import java.util.List;

@Validated
@RestController
@RequestMapping(path = "/users/{userId}/events")
@RequiredArgsConstructor
public class PrivateEventController {

    private static final String EVENT_ID_PATH = "/{eventId}";
    private static final String DEFAULT_FROM = "0";
    private static final String DEFAULT_SIZE = "10";

    private final EventService eventService;

    @GetMapping
    public List<EventForInitiatorDto> getEventsByInitiatorId(
            @PathVariable Long userId,
            @RequestParam(defaultValue = DEFAULT_FROM) @PositiveOrZero int from,
            @RequestParam(defaultValue = DEFAULT_SIZE) @Positive int size) {
        return eventService.getEventsByInitiatorId(userId, from, size);
    }

    @GetMapping(EVENT_ID_PATH)
    public EventForInitiatorDto findEventByInitiatorIdAndEventId(
            @PathVariable Long userId,
            @PathVariable Long eventId) {
        return eventService.findEventByInitiatorIdAndEventId(userId, eventId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EventFullDto createEvent(
            @Valid @RequestBody NewEventDto newEventDto,
            @PathVariable Long userId) {
        return eventService.createEvent(newEventDto, userId);
    }

    @PatchMapping(EVENT_ID_PATH)
    public EventFullDto updateEvent(
            @Valid @RequestBody UpdateEventUserRequest dto,
            @PathVariable Long userId,
            @PathVariable Long eventId) {
        return eventService.updateEvent(dto, userId, eventId);
    }
}