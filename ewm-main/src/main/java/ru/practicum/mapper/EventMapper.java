package ru.practicum.mapper;

import lombok.experimental.UtilityClass;
import ru.practicum.dto.event.AdminStateAction;
import ru.practicum.dto.event.EventFullDto;
import ru.practicum.dto.event.EventShortDto;
import ru.practicum.dto.event.EventForAdminDto;
import ru.practicum.dto.event.EventForInitiatorDto;
import ru.practicum.dto.event.Location;
import ru.practicum.dto.event.NewEventDto;
import ru.practicum.dto.event.UpdateEventAdminRequest;
import ru.practicum.dto.event.UpdateEventUserRequest;
import ru.practicum.dto.event.UserStateAction;
import ru.practicum.model.Category;
import ru.practicum.model.Event;
import ru.practicum.model.EventState;
import ru.practicum.model.LocationModel;
import ru.practicum.model.User;

import java.time.LocalDateTime;

@UtilityClass
public class EventMapper {

    private static final String defaultComment = "Событие отклонено администратором без указания причины";

    public static Event mapToEvent(NewEventDto dto, Category category, User user) {
        Event event = new Event();

        event.setAnnotation(dto.getAnnotation());
        event.setCategory(category);
        event.setDescription(dto.getDescription());
        event.setEventDate(dto.getEventDate());
        event.setInitiator(user);

        LocationModel location = new LocationModel(dto.getLocation().getLat(), dto.getLocation().getLon());
        event.setLocation(location);

        event.setPaid(dto.isPaid());
        event.setParticipantLimit(dto.getParticipantLimit());
        event.setRequestModeration(dto.getRequestModeration() != null ? dto.getRequestModeration() : true);

        event.setState(EventState.PENDING);
        event.setTitle(dto.getTitle());
        event.setCreatedOn(LocalDateTime.now());

        return event;
    }

    public static EventFullDto mapToEventFullDto(Event event) {

        Location location = new Location(event.getLocation().getLat(), event.getLocation().getLon());

        return EventFullDto.builder()
                .id(event.getId())
                .annotation(event.getAnnotation())
                .category(CategoryMapper.mapToCategoryDto(event.getCategory()))
                .confirmedRequests(0L)
                .createdOn(event.getCreatedOn())
                .description(event.getDescription())
                .eventDate(event.getEventDate())
                .initiator(UserMapper.mapToUserShortDto(event.getInitiator()))
                .location(location)
                .paid(event.getPaid())
                .participantLimit(event.getParticipantLimit())
                .publishedOn(event.getPublishedOn())
                .requestModeration(event.getRequestModeration())
                .state(event.getState())
                .title(event.getTitle())
                .views(0L)
                .build();
    }

    public static EventForInitiatorDto mapToEventForInitiatorDto(Event event) {
        Location location = new Location(event.getLocation().getLat(), event.getLocation().getLon());

        return EventForInitiatorDto.builder()
                .id(event.getId())
                .annotation(event.getAnnotation())
                .category(CategoryMapper.mapToCategoryDto(event.getCategory()))
                .confirmedRequests(0L)
                .createdOn(event.getCreatedOn())
                .description(event.getDescription())
                .eventDate(event.getEventDate())
                .initiator(UserMapper.mapToUserShortDto(event.getInitiator()))
                .location(location)
                .paid(event.getPaid())
                .participantLimit(event.getParticipantLimit())
                .publishedOn(event.getPublishedOn())
                .requestModeration(event.getRequestModeration())
                .state(event.getState())
                .title(event.getTitle())
                .views(0L)
                .adminComment(event.getAdminComment())
                .build();
    }

    public static EventForAdminDto mapToEventForAdminDto(Event event) {
        Location location = new Location(event.getLocation().getLat(), event.getLocation().getLon());

        return EventForAdminDto.builder()
                .id(event.getId())
                .annotation(event.getAnnotation())
                .category(CategoryMapper.mapToCategoryDto(event.getCategory()))
                .confirmedRequests(0L)
                .createdOn(event.getCreatedOn())
                .description(event.getDescription())
                .eventDate(event.getEventDate())
                .initiator(UserMapper.mapToUserShortDto(event.getInitiator()))
                .location(location)
                .paid(event.getPaid())
                .participantLimit(event.getParticipantLimit())
                .publishedOn(event.getPublishedOn())
                .requestModeration(event.getRequestModeration())
                .state(event.getState())
                .title(event.getTitle())
                .views(0L)
                .adminComment(event.getAdminComment())
                .build();
    }

    public static EventFullDto mapToEventFullDto(Event event, Long views) {
        EventFullDto dto = mapToEventFullDto(event);
        dto.setViews(views);
        return dto;
    }

    public static EventFullDto mapToEventFullDto(Event event, Long views, Long confirmedCount) {
        EventFullDto dto = mapToEventFullDto(event);
        dto.setViews(views);
        dto.setConfirmedRequests(confirmedCount);
        return dto;
    }

    public static Event updateEventFields(Event eventToUpdate, UpdateEventUserRequest dto) {
        if (dto.getAnnotation() != null && !dto.getAnnotation().isBlank()) {
            eventToUpdate.setAnnotation(dto.getAnnotation());
        }
        if (dto.getDescription() != null && !dto.getDescription().isBlank()) {
            eventToUpdate.setDescription(dto.getDescription());
        }
        if (dto.getEventDate() != null) {
            eventToUpdate.setEventDate(dto.getEventDate());
        }
        if (dto.getLocation() != null) {
            eventToUpdate.setLocation(new LocationModel(dto.getLocation().getLat(), dto.getLocation().getLon()));
        }
        if (dto.getPaid() != null) {
            eventToUpdate.setPaid(dto.getPaid());
        }
        if (dto.getParticipantLimit() != null) {
            eventToUpdate.setParticipantLimit(dto.getParticipantLimit());
        }
        if (dto.getRequestModeration() != null) {
            eventToUpdate.setRequestModeration(dto.getRequestModeration());
        }
        if (dto.getStateAction() != null) {
            if (dto.getStateAction().equals(UserStateAction.SEND_TO_REVIEW)) {
                eventToUpdate.setState(EventState.PENDING);
            } else if (dto.getStateAction().equals(UserStateAction.CANCEL_REVIEW)) {
                eventToUpdate.setState(EventState.CANCELED);
            }
        }
        if (dto.getTitle() != null && !dto.getTitle().isBlank()) {
            eventToUpdate.setTitle(dto.getTitle());
        }
        return eventToUpdate;
    }

    public static Event updateEventFields(Event eventToUpdate, UpdateEventAdminRequest dto) {
        if (dto.getAnnotation() != null && !dto.getAnnotation().isBlank()) {
            eventToUpdate.setAnnotation(dto.getAnnotation());
        }
        if (dto.getDescription() != null && !dto.getDescription().isBlank()) {
            eventToUpdate.setDescription(dto.getDescription());
        }
        if (dto.getEventDate() != null) {
            eventToUpdate.setEventDate(dto.getEventDate());
        }
        if (dto.getLocation() != null) {
            eventToUpdate.setLocation(new LocationModel(dto.getLocation().getLat(), dto.getLocation().getLon()));
        }
        if (dto.getPaid() != null) {
            eventToUpdate.setPaid(dto.getPaid());
        }
        if (dto.getParticipantLimit() != null) {
            eventToUpdate.setParticipantLimit(dto.getParticipantLimit());
        }
        if (dto.getRequestModeration() != null) {
            eventToUpdate.setRequestModeration(dto.getRequestModeration());
        }
        if (dto.getStateAction() != null) {
            if (dto.getStateAction().equals(AdminStateAction.PUBLISH_EVENT)) {
                eventToUpdate.setState(EventState.PUBLISHED);
                eventToUpdate.setPublishedOn(LocalDateTime.now());
            } else if (dto.getStateAction().equals(AdminStateAction.REJECT_EVENT)) {
                eventToUpdate.setState(EventState.CANCELED);
            }
        }
        if (dto.getTitle() != null && !dto.getTitle().isBlank()) {
            eventToUpdate.setTitle(dto.getTitle());
        }

        if (dto.getStateAction() == AdminStateAction.REJECT_EVENT) {
            if (dto.getCommentOnEvent() != null && !dto.getCommentOnEvent().isBlank()) {
                eventToUpdate.setAdminComment(dto.getCommentOnEvent());
            } else {
                eventToUpdate.setAdminComment(defaultComment);
            }
        }
        return eventToUpdate;
    }

    public static EventShortDto mapToEventShortDto(Event event, Long views) {
        EventShortDto dto = new EventShortDto();
        dto.setId(event.getId());
        dto.setAnnotation(event.getAnnotation());
        dto.setCategory(CategoryMapper.mapToCategoryDto(event.getCategory()));
        dto.setConfirmedRequests(0L);
        dto.setEventDate(event.getEventDate());
        dto.setInitiator(UserMapper.mapToUserShortDto(event.getInitiator()));
        dto.setPaid(event.getPaid());
        dto.setTitle(event.getTitle());
        dto.setViews(views);

        return dto;
    }
}