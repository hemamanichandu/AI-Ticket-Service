package com.example.ticket_service.service;


import com.example.ticket_service.AIClient;
import com.example.ticket_service.PromptRequest;
import com.example.ticket_service.model.Ticket;
import com.example.ticket_service.repo.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketService {

    private final TicketRepository repo;
    private final AIClient aiClient;

    public TicketService(TicketRepository repo, AIClient aiClient) {
        this.repo = repo;
        this.aiClient = aiClient;
    }

   /* public Ticket createTicket(Ticket ticket) {

        ticket.setStatus("OPEN");

        String aiResponse = aiClient.generate(ticket.getDescription());

        ticket.setAiResponse(aiResponse);

        return repo.save(ticket);
    }*/
   public Ticket createTicket(Ticket ticket) {
       ticket.setStatus("OPEN");

       PromptRequest req = new PromptRequest(ticket.getDescription());
       String aiResponse = aiClient.generate(req);

       ticket.setAiResponse(aiResponse);

       return repo.save(ticket);
   }

    public List<Ticket> getAll() {
        return repo.findAll();
    }
}