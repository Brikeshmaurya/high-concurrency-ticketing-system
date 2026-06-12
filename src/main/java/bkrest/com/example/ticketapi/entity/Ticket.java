package bkrest.com.example.ticketapi.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="tickets")
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="Ticket Type can't be Blanked...")
    @Column(nullable = false)
    private String ticketType;

    @Positive(message = "Price will be above than 0")
    @Column(nullable = false)
    private Double price;

    @ManyToOne
    @JoinColumn(name = "event_id" , nullable = false)
        private Event event;


}
