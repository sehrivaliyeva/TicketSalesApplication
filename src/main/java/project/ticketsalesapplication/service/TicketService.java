package project.ticketsalesapplication.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import project.ticketsalesapplication.entity.Ticket;
import project.ticketsalesapplication.repository.TicketRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TicketService {
    private final TicketRepository ticketRepository;

    public void saveTicket(Ticket ticket) {
        ticketRepository.save(ticket);
    }

    public Optional<Ticket> getById(Long id) {
        return ticketRepository.findById(id);
    }

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    public void updateTicket(Long id, Ticket ticket) {
        Ticket ticket1 = ticketRepository.findById(String.valueOf(id));
        ticket1.setName(ticket.getName());
        ticket1.setPrice(ticket.getPrice());
        ticket1.setQuantity(ticket.getQuantity());
        ticketRepository.save(ticket1);
    }

    public void delete(Long id) {
        ticketRepository.deleteById(id);
    }
}
