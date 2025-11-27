package com.stallbooking.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "stall")
public class StallEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "stall_id")
    private Long stallId;

    @Column(name = "venue", nullable = false, length = 100, unique = true)
    private String venue;

    @Column(name = "slot_available")
    private Integer slotAvailable;


    public Long getStallId() { return stallId; }
    public void setStallId(Long stallId) { this.stallId = stallId; }

    public String getVenue() { return venue; }
    public void setVenue(String venue) { this.venue = venue; }

    public Integer getSlotAvailable() { return slotAvailable; }
    public void setSlotAvailable(Integer slotAvailable) { this.slotAvailable = slotAvailable; }
}
