package bkrest.com.example.ticketapi.service;

import bkrest.com.example.ticketapi.entity.Event;
import bkrest.com.example.ticketapi.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    //Adding new Event in DB
    public Event newEvent(Event event){

        return eventRepository.save(event);
    }

    //Getting Events from DB
    public List<Event> getAllEvents(){
        return eventRepository.findAll();
    }
}
