package bkrest.com.example.ticketapi.service;

import bkrest.com.example.ticketapi.dto.TicketResponseDTO;
import bkrest.com.example.ticketapi.entity.Event;
import bkrest.com.example.ticketapi.entity.Ticket;
import bkrest.com.example.ticketapi.repository.EventRepository;
import bkrest.com.example.ticketapi.repository.TicketRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private EventRepository eventRepository;

    @Transactional
    public TicketResponseDTO bookTicket(Long eventId, Ticket ticket) {


//        Event event = eventRepository.findById(eventId)
//                .orElseThrow(() -> new RuntimeException("Error: Event not found!!"));

        Event event = eventRepository.findByIdWithLock(eventId)
                .orElseThrow(() -> new RuntimeException("Sorry: Event Doesn't Exist!"));

        if(event.getAvailableTickets() <= 0){
            throw new RuntimeException("Sorry: Ticket from this Event is Soled out!! Thank You..");
        }

        ticket.setEvent(event);
        Ticket savedTicket =  ticketRepository.save(ticket);

        event.setAvailableTickets(event.getAvailableTickets() - 1);
        eventRepository.save(event);

        TicketResponseDTO responseDTO = new TicketResponseDTO();
        responseDTO.setTicketId(savedTicket.getId());
        responseDTO.setTicketType(savedTicket.getTicketType());
        responseDTO.setPrice(savedTicket.getPrice());

        responseDTO.setEventName(savedTicket.getEvent().getEventName());

        return responseDTO;
    }
}

