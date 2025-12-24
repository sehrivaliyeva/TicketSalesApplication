package project.ticketsalesapplication.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import project.ticketsalesapplication.dto.TicketRequestDto;
import project.ticketsalesapplication.entity.Ticket;
import project.ticketsalesapplication.service.TicketService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("v1/ticket")
@RequiredArgsConstructor
public class TicketController {
    private final TicketService ticketService;

    @PostMapping("/save")
    public void saveTicket(@RequestBody TicketRequestDto ticketRequestDto) {
        ticketService.save(ticketRequestDto);
    }

    @GetMapping("/{id}")
    public Optional<Ticket> getById(@PathVariable Long id) {
        return ticketService.getById(id);
    }

    @GetMapping("/all")
    public List<Ticket> getAllTickets() {
        return ticketService.getAllTickets();
    }

    @PutMapping("/{id}/update")
    public void updateTicket(@PathVariable Long id, @RequestBody Ticket ticket) {
        ticketService.updateTicket(id, ticket);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        ticketService.delete(id);
    }

}
