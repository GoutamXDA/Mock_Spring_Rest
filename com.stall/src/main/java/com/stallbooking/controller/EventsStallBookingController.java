package com.stallbooking.controller;

import com.stallbooking.dto.CustomerDTO;
import com.stallbooking.service.EventsStallService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
@Validated
public class EventsStallBookingController {

    @Autowired
    private EventsStallService eventsStallService;

    @GetMapping("/stallbooking/customers")
    public ResponseEntity<List<String>> getCustomerEmailldsByEventVenue(
            @RequestParam("venue")
            @NotBlank(message = "{stall.venue.notblank}")
            @Pattern(regexp = "^(?i)(BoardRoom|Amphitheatre|Saucer)$", message = "{stall.venue.invalid}")
            String venue) {

        List<String> emails = eventsStallService.getCustomerEmailldsByEventVenue(venue.trim());
        return new ResponseEntity<>(emails, HttpStatus.OK);
    }

    @PostMapping("/stallbooking/booking")
    public ResponseEntity<String> registerCustomer(@Valid @RequestBody CustomerDTO customerDTO) {
        String message = eventsStallService.registerCustomer(customerDTO);
        return new ResponseEntity<>(message, HttpStatus.CREATED);
    }
}