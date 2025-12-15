package project.ticketsalesapplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import project.ticketsalesapplication.entity.Ticket;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
   Ticket findById(String name);


}
