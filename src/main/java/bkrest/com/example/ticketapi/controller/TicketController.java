package bkrest.com.example.ticketapi.controller;

import bkrest.com.example.ticketapi.dto.TicketResponseDTO;
import bkrest.com.example.ticketapi.entity.Ticket;
import bkrest.com.example.ticketapi.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/events")
public class TicketController {

    @Autowired
    private TicketService ticketService;

    @PostMapping("/{eventId}/tickets")
    public ResponseEntity<TicketResponseDTO> bookTicket(@PathVariable("eventId") Long eventId,@Valid @RequestBody Ticket ticket) {
        TicketResponseDTO savedTicket = ticketService.bookTicket(eventId, ticket);
        return ResponseEntity.ok(savedTicket);
    }
}
