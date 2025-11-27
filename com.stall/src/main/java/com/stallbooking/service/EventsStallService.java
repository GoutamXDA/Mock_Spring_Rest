package com.stallbooking.service;

import com.stallbooking.dto.CustomerDTO;

import java.util.List;

public interface EventsStallService {
    String registerCustomer(CustomerDTO customerDTO);
    List<String> getCustomerEmailldsByEventVenue(String venue);
}