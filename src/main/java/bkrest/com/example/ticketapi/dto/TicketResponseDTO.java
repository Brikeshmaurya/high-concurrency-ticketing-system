package bkrest.com.example.ticketapi.dto;

import lombok.Data;

@Data
public class TicketResponseDTO {
    private long ticketId;
    private String ticketType;
    private double price;
    private String eventName;
}
