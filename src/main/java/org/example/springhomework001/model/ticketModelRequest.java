package org.example.springhomework001.model;

import lombok.Data;
import org.example.springhomework001.enums.Status;

import java.time.LocalDate;

@Data
public class ticketModelRequest {
    private String passengerName;
    private LocalDate travelDate;
    private String sourceStation;
    private String destinationStation;
    private Double price;
    private Boolean paymentStatus;
    private Status ticketStatus;
    private String seatNumber;
}
