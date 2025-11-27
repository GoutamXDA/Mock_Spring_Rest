package com.stallbooking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class StallDTO {

    private Long stallid;

    @NotBlank(message = "{stall.venue.notpresent}")
    @Pattern(regexp = "^(?i)(Saucer|Amphitheatre|BoardRoom)$", message = "{stall.venue.invalid}")
    private String venue;

    private Integer slotAvailable;

    // getters/setters
    public Long getStallid() { return stallid; }
    public void setStallid(Long stallid) { this.stallid = stallid; }

    public String getVenue() { return venue; }
    public void setVenue(String venue) { this.venue = venue; }

    public Integer getSlotAvailable() { return slotAvailable; }
    public void setSlotAvailable(Integer slotAvailable) { this.slotAvailable = slotAvailable; }
}