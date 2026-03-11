package org.example.springhomework001.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class updateMultiTickets {
    private List<Integer> ticketId;
    private Boolean paymentStatus;
}
