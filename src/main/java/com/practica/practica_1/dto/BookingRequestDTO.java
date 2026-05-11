package com.practica.practica_1.dto;

import java.time.ZonedDateTime;

public class BookingRequestDTO {

    private Integer spaceId;

    private ZonedDateTime startTime;

    private ZonedDateTime endTime;

    public BookingRequestDTO() {
    }

    public BookingRequestDTO(Integer spaceId, ZonedDateTime startTime, ZonedDateTime endTime) {
        this.spaceId = spaceId;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public Integer getSpaceId() {
        return spaceId;
    }

    public void setSpaceId(Integer spaceId) {
        this.spaceId = spaceId;
    }

    public ZonedDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(ZonedDateTime startTime) {
        this.startTime = startTime;
    }

    public ZonedDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(ZonedDateTime endTime) {
        this.endTime = endTime;
    }
}
