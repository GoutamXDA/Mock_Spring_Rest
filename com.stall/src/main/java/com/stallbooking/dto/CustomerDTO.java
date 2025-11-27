package com.stallbooking.dto;

import com.stallbooking.entity.CustomerEntity;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;

public class CustomerDTO {

    @NotBlank(message = "{customer.name.notpresent}")
    @Pattern(regexp = "^[A-Z][a-z]+( [A-Z][a-z]+)?$", message = "{customer.name.invalid}")
    private String customerName;

    @NotBlank(message = "{customer.emailid.notblank}")
    @Email(message = "{customer.emailid.invalid}")
    private String emailId;

    @NotNull(message = "{customer.eventdate.notpresent}")
    private LocalDate eventDate;

    @NotBlank(message = "{customer.eventname.notpresent}")
    @Pattern(regexp = "^(?i)(Talentday|Wonderland|Scavengerhunt)$", message = "{customer.eventname.invalid}")
    private String eventName;

    @NotNull(message = "{customer.stall.notpresent}")
    @Valid
    private StallDTO stallDTO;

    // helper that returns a CustomerEntity mapped from DTO (hint in your description)
    public CustomerEntity prepareCustomerEntity() {
        CustomerEntity e = new CustomerEntity();
        e.setCustomerName(this.customerName);
        e.setEmailId(this.emailId);
        e.setEventDate(this.eventDate);
        e.setEventName(this.eventName);
        return e;
    }

    // getters/setters
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getEmailId() { return emailId; }
    public void setEmailId(String emailId) { this.emailId = emailId; }

    public LocalDate getEventDate() { return eventDate; }
    public void setEventDate(LocalDate eventDate) { this.eventDate = eventDate; }

    public String getEventName() { return eventName; }
    public void setEventName(String eventName) { this.eventName = eventName; }

    public StallDTO getStallDTO() { return stallDTO; }
    public void setStallDTO(StallDTO stallDTO) { this.stallDTO = stallDTO; }
}