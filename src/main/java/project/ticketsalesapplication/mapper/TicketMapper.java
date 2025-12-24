package project.ticketsalesapplication.mapper;

import org.mapstruct.Mapper;
import project.ticketsalesapplication.dto.TicketRequestDto;
import project.ticketsalesapplication.entity.Ticket;

@Mapper(componentModel = "spring")
public interface TicketMapper {

    Ticket mapToTicket(TicketRequestDto ticketRequestDto);
}
