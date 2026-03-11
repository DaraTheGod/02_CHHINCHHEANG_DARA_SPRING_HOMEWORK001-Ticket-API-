package org.example.springhomework001.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.example.springhomework001.dto.updateMultiTickets;
import org.example.springhomework001.enums.Status;
import org.example.springhomework001.model.ticketModel;
import org.example.springhomework001.model.ticketModelRequest;
import org.example.springhomework001.response.apiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("api/v1/tickets")
public class controllerTickets {
    private final List<ticketModel> TICKET_LIST = new ArrayList<>();
    private final AtomicInteger ATOMIC_INTEGER = new AtomicInteger(0);

    public controllerTickets() {
        TICKET_LIST.add(new ticketModel(ATOMIC_INTEGER.incrementAndGet(), "Dara", LocalDate.of(2026,3,12),"Phnom Penh","Siem Reap",15.0,true,Status.BOOKED,"1"));
        TICKET_LIST.add(new ticketModel(ATOMIC_INTEGER.incrementAndGet(), "Sokha", LocalDate.of(2026,3,12),"Phnom Penh","Battambang",18.0,true,Status.BOOKED,"2"));
        TICKET_LIST.add(new ticketModel(ATOMIC_INTEGER.incrementAndGet(), "Vanna", LocalDate.of(2026,3,13),"Siem Reap","Phnom Penh",20.0,false, Status.COMPLETED,"3"));
        TICKET_LIST.add(new ticketModel(ATOMIC_INTEGER.incrementAndGet(), "Sophy", LocalDate.of(2026,3,14),"Battambang","Phnom Penh",17.5,true,Status.COMPLETED,"4"));
        TICKET_LIST.add(new ticketModel(ATOMIC_INTEGER.incrementAndGet(), "Rith", LocalDate.of(2026,3,15),"Phnom Penh","Kampot",12.0,false,Status.CANCELLED,"5"));
        TICKET_LIST.add(new ticketModel(ATOMIC_INTEGER.incrementAndGet(), "Nita", LocalDate.of(2026,3,15),"Kampot","Phnom Penh",12.0,true,Status.BOOKED,"6"));
        TICKET_LIST.add(new ticketModel(ATOMIC_INTEGER.incrementAndGet(), "Chan", LocalDate.of(2026,3,16),"Phnom Penh","Sihanoukville",22.0,true,Status.BOOKED,"7"));
        TICKET_LIST.add(new ticketModel(ATOMIC_INTEGER.incrementAndGet(), "Mony", LocalDate.of(2026,3,16),"Sihanoukville","Phnom Penh",22.0,false,Status.CANCELLED,"8"));
        TICKET_LIST.add(new ticketModel(ATOMIC_INTEGER.incrementAndGet(), "Bora", LocalDate.of(2026,3,17),"Phnom Penh","Siem Reap",19.0,true,Status.COMPLETED,"9"));
        TICKET_LIST.add(new ticketModel(ATOMIC_INTEGER.incrementAndGet(), "Kanha", LocalDate.of(2026,3,12),"Siem Reap","Battambang",10.0,true,Status.BOOKED,"10"));
    }

    @Operation(
            summary = "Get all tickets"
    )
    @GetMapping
    public ResponseEntity<apiResponse<List<ticketModel>>> getTicketList(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        int start = (page - 1) * size;
        int end = Math.min(start + size, TICKET_LIST.size());
        if (start >= TICKET_LIST.size()) {
            apiResponse<List<ticketModel>> response = new apiResponse<>(
                    true,
                    "Tickets retrieved successfully",
                    HttpStatus.OK,
                    null,
                    LocalDateTime.now()
            );
            return new ResponseEntity<>(response,  HttpStatus.OK);
        }
        apiResponse<List<ticketModel>> response = new apiResponse<>(
            true,
            "Tickets retrieved successfully",
            HttpStatus.OK,
            TICKET_LIST.subList(start, end),
            LocalDateTime.now()
        );
        return new ResponseEntity<>(response,  HttpStatus.OK);
    }

    @Operation(
            summary = "Get a ticket by ID"
    )
    @GetMapping("/{ticket-id}")
    public ResponseEntity<apiResponse<ticketModel>> getTicketListById(@PathVariable("ticket-id") Integer id) {
        Optional<ticketModel> findTicket = TICKET_LIST.stream()
                .filter(ticket -> ticket.getTicketId().equals(id))
                .findFirst();

        if (findTicket.isPresent()) {
            apiResponse<ticketModel> response = new apiResponse<>(
                    true,
                    "Ticket fetched successfully",
                    HttpStatus.OK,
                    findTicket.get(),
                    LocalDateTime.now()
            );
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        else {
            apiResponse<ticketModel> response = new apiResponse<>(
                    false,
                    "No tickets found with the given ID",
                    HttpStatus.NOT_FOUND,
                    null,
                    LocalDateTime.now()
            );
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    @Operation(
            summary = "Delete a ticket by ID"
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<apiResponse<List<ticketModel>>> deleteTicket(@PathVariable Integer id) {
        Optional<ticketModel> findTicket = TICKET_LIST.stream()
                .filter(ticket -> ticket.getTicketId().equals(id))
                .findFirst();

        if (findTicket.isEmpty()) {
            apiResponse<List<ticketModel>> response = new apiResponse<>(
                    false,
                    "Ticket not found",
                    HttpStatus.NOT_FOUND,
                    null,
                    LocalDateTime.now()
            );
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
        else {
            TICKET_LIST.remove(findTicket.get());
            apiResponse<List<ticketModel>> response = new apiResponse<>(
                    true,
                    "Ticket deleted successfully",
                    HttpStatus.OK,
                    null,
                    LocalDateTime.now()
            );
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }

    @Operation(
            summary = "Search for tickets by passenger name"
    )
    @GetMapping("/search")
    public ResponseEntity<apiResponse<List<ticketModel>>> getTicketListByName(@RequestParam String name) {
        List<ticketModel> filteredTickets = TICKET_LIST.stream()
                .filter(ticket -> ticket.getPassengerName().toLowerCase().contains(name.toLowerCase()))
                .toList();
        if (filteredTickets.isEmpty()) {
            apiResponse<List<ticketModel>> response = new apiResponse<>(
                    false,
                    "No passengers found with the given Name",
                    HttpStatus.NOT_FOUND,
                    null,
                    LocalDateTime.now()
            );
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
        else {
            apiResponse<List<ticketModel>> response = new apiResponse<>(
                    true,
                    "Passengers found with the given Name",
                    HttpStatus.OK,
                    filteredTickets,
                    LocalDateTime.now()
            );
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }

    @Operation(
            summary = "Filter tickets by status and travel date"
    )
    @GetMapping("/filter")
    public ResponseEntity<apiResponse<List<ticketModel>>> getTicketListByStatusAndDate(@RequestParam Status status, @RequestParam LocalDate date) {
        List<ticketModel> filteredTickets = TICKET_LIST.stream()
                .filter(ticket -> ticket.getTicketStatus().equals(status) && ticket.getTravelDate().equals(date))
                .toList();
        if (filteredTickets.isEmpty()) {
            apiResponse<List<ticketModel>> response = new apiResponse<>(
                    true,
                    "No tickets found with given filters",
                    HttpStatus.OK,
                    null,
                    LocalDateTime.now()
            );
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        else {
            apiResponse<List<ticketModel>> response = new apiResponse<>(
                    true,
                    "Tickets filtered successfully",
                    HttpStatus.OK,
                    filteredTickets,
                    LocalDateTime.now()
            );
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }

    @Operation(
            summary = "Create a new Ticket"
    )
    @PostMapping
    public ResponseEntity<apiResponse<ticketModel>> addTicket(@RequestBody ticketModelRequest req) {
        ticketModel ticket = new ticketModel();
        ticket.setTicketId(ATOMIC_INTEGER.incrementAndGet());
        ticket.setPassengerName(req.getPassengerName());
        ticket.setTravelDate(req.getTravelDate());
        ticket.setSourceStation(req.getSourceStation());
        ticket.setDestinationStation(req.getDestinationStation());
        ticket.setPrice(req.getPrice());
        ticket.setPaymentStatus(req.getPaymentStatus());
        ticket.setTicketStatus(req.getTicketStatus());
        ticket.setSeatNumber(req.getSeatNumber());
        TICKET_LIST.add(ticket);
        apiResponse<ticketModel> response = new apiResponse<>(
                true,
                "Ticket created successfully",
                HttpStatus.CREATED,
                ticket,
                LocalDateTime.now()
        );
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Operation(
            summary = "Update a ticket by ID"
    )
    @PutMapping("/{id}")
    public ResponseEntity<apiResponse<ticketModel>> updateTicket(@PathVariable Integer id, @RequestBody ticketModelRequest req) {
        Optional<ticketModel> findTicket = TICKET_LIST.stream()
                .filter(ticket -> ticket.getTicketId().equals(id))
                .findFirst();
        if (findTicket.isPresent()) {
            ticketModel ticket = new ticketModel();
            ticket.setTicketId(id);
            ticket.setPassengerName(req.getPassengerName());
            ticket.setTravelDate(req.getTravelDate());
            ticket.setSourceStation(req.getSourceStation());
            ticket.setDestinationStation(req.getDestinationStation());
            ticket.setPrice(req.getPrice());
            ticket.setPaymentStatus(req.getPaymentStatus());
            ticket.setTicketStatus(req.getTicketStatus());
            ticket.setSeatNumber(req.getSeatNumber());
            TICKET_LIST.set(id-1, ticket);
            apiResponse<ticketModel> response = new apiResponse<>(
                    true,
                    "Ticket updated successfully",
                    HttpStatus.OK,
                    ticket,
                    LocalDateTime.now()
            );
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        else {
            apiResponse<ticketModel> response = new apiResponse<>(
                    false,
                    "No tickets found with the given ID",
                    HttpStatus.NOT_FOUND,
                    null,
                    LocalDateTime.now()
            );
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }

    @Operation(
            summary = "Create multiple new tickets"
    )
    @PostMapping("bulk")
    public ResponseEntity<apiResponse<List<ticketModel>>> addMultiTicket(@RequestBody List<ticketModelRequest> tickets) {
        List<ticketModel> createdTickets = tickets.stream()
                .map(req -> {
                    ticketModel ticket = new ticketModel();
                    ticket.setTicketId(ATOMIC_INTEGER.incrementAndGet());
                    ticket.setPassengerName(req.getPassengerName());
                    ticket.setTravelDate(req.getTravelDate());
                    ticket.setSourceStation(req.getSourceStation());
                    ticket.setDestinationStation(req.getDestinationStation());
                    ticket.setPrice(req.getPrice());
                    ticket.setPaymentStatus(req.getPaymentStatus());
                    ticket.setTicketStatus(req.getTicketStatus());
                    ticket.setSeatNumber(req.getSeatNumber());
                    return ticket;
                })
                .toList();

        TICKET_LIST.addAll(createdTickets);
        apiResponse<List<ticketModel>> response = new apiResponse<>(
                true,
                "Ticket created successfully",
                HttpStatus.CREATED,
                createdTickets,
                LocalDateTime.now()
        );
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @Operation(
            summary = "Update payment status of multiple tickets"
    )
    @PutMapping("/bulk")
    public ResponseEntity<apiResponse<List<ticketModel>>> updateMultiTicket (@RequestBody updateMultiTickets req) {
        List<ticketModel> updateMultiTickets = TICKET_LIST.stream()
                .filter(ticket -> req.getTicketId().contains(ticket.getTicketId()))
                .peek(ticket -> ticket.setPaymentStatus(req.getPaymentStatus()))
                .toList();
        if (!updateMultiTickets.isEmpty()) {
            apiResponse<List<ticketModel>> response = new apiResponse<>(
                    true,
                    "Payment status updated successfully",
                    HttpStatus.OK,
                    updateMultiTickets,
                    LocalDateTime.now()
            );
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
        else {
            apiResponse<List<ticketModel>> response = new apiResponse<>(
                    false,
                    "No tickets were updated",
                    HttpStatus.NOT_FOUND,
                    null,
                    LocalDateTime.now()
            );
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }
}