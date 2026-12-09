package com.ticketflow.eventcatalog.config;

import com.ticketflow.eventcatalog.entity.Event;
import com.ticketflow.eventcatalog.repository.EventRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.time.LocalDateTime;
import java.util.List;

@Configuration
public class EventDataInitializer {

    @Bean
    CommandLineRunner initEvents(EventRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                List<Event> events = List.of(
                    createEvent("Coldplay Live", "Concert en plein air", LocalDateTime.of(2027, 3, 20, 20, 0), "Stade de Rades", 60.0),
                    createEvent("Dune Part Two", "Avant-première exclusive", LocalDateTime.of(2027, 2, 15, 19, 0), "Cinéphile Tunis", 25.0),
                    createEvent("Jazz Fusion Night", "Soirée jazz au coucher du soleil", LocalDateTime.of(2027, 4, 10, 18, 30), "Théâtre Municipal", 40.0),
                    createEvent("Tech Summit 2027", "Conférence sur l'IA et l'innovation", LocalDateTime.of(2027, 5, 5, 9, 0), "Palais des Congrès", 80.0)
                );
                repository.saveAll(events);
                System.out.println("Initialized " + events.size() + " events");
            }
        };
    }

    private Event createEvent(String name, String description, LocalDateTime date, String venue, double price) {
        Event event = new Event();
        event.setName(name);
        event.setDescription(description);
        event.setEventDate(date);
        event.setVenue(venue);
        event.setBasePrice(price);
        return event;
    }
}