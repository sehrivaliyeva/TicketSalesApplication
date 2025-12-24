package project.ticketsalesapplication.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TicketRequestDto {

    private String name;
    private int price;
    private int quantity;
    private Long personId;
}
