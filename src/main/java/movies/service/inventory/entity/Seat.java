package movies.service.inventory.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Seat {
    @Id
    @GeneratedValue
    private Long id;

    private String showId;
    private String seatNumber;

    @Enumerated(EnumType.STRING)
    private SeatStatus status;

    private String lockedBy;

}
