package com.stallbooking.service;

import com.stallbooking.dto.CustomerDTO;
import com.stallbooking.entity.CustomerEntity;
import com.stallbooking.entity.StallEntity;
import com.stallbooking.exception.EventsStallBookingException;
import com.stallbooking.repository.CustomerRepository;
import com.stallbooking.repository.StallRepository;
import com.stallbooking.util.EventsStallBookingConstants;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.core.env.Environment;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EventsStallServiceImpl implements EventsStallService {

    @Autowired
    private StallRepository stallRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private Environment environment;

    @Override
    @Transactional
    public String registerCustomer(CustomerDTO customerDTO) {

        String venue = customerDTO.getStallDTO().getVenue().trim();
        Optional<StallEntity> optStall = stallRepository.findByVenueIgnoreCase(venue);
        if (optStall.isEmpty()) {
            throw new EventsStallBookingException("Stall not found for venue: " + venue);
        }
        StallEntity stallEntity = optStall.get();

        LocalDate today = LocalDate.now();
        if (customerDTO.getEventDate() == null || !customerDTO.getEventDate().equals(today.plusDays(1))) {
            throw new EventsStallBookingException(EventsStallBookingConstants.STALL_BOOKING_NOT_ALLOWED);
        }

        Integer slotAvailable = stallEntity.getSlotAvailable();
        if (slotAvailable == null || slotAvailable <= 0) {
            throw new EventsStallBookingException(EventsStallBookingConstants.EVENT_STALL_VENUE_BOOKING_CLOSED);
        }

        Optional<CustomerEntity> optCustomer = customerRepository.findByEmailIdIgnoreCase(customerDTO.getEmailId().trim());
        if (optCustomer.isPresent()) {
            throw new EventsStallBookingException(EventsStallBookingConstants.CUSTOMER_ALREADY_REGISTERED);
        }

        stallEntity.setSlotAvailable(slotAvailable - 1);
        stallRepository.save(stallEntity);


        CustomerEntity customerEntity = customerDTO.prepareCustomerEntity();
        customerEntity.setStallEntity(stallEntity);

        CustomerEntity saved = customerRepository.save(customerEntity);

        String template = environment.getProperty(EventsStallBookingConstants.CUSTOMER_REGISTRATION_SUCCESS);
        String response = String.format(template == null ? "Customer registered. Id: %s" : template, saved.getCustomerId());

        return response;
    }

    @Override
    public List<String> getCustomerEmailldsByEventVenue(String venue) {
        String v = venue.trim();
        List<CustomerEntity> customers = customerRepository.findByStallEntity_VenueIgnoreCase(v);
        return customers.stream()
                .map(CustomerEntity::getEmailId)
                .collect(Collectors.toList());
    }
}