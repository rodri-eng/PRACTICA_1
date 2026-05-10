package com.practica.practica_1.model;

import jakarta.persistence.*;

import java.time.ZonedDateTime;

@Entity
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name="booking_id", nullable = false)
    private Booking booking;

    @ManyToOne
    @JoinColumn(name="user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private ZonedDateTime reservedAt;

    @Column(nullable = false)
    private ZonedDateTime expiresAt;

    private String status="PENDING";

    public Reservation() {
    }

    public Reservation(Long id, Booking booking, User user, ZonedDateTime reservedAt, ZonedDateTime expiresAt, String status) {
        this.id = id;
        this.booking = booking;
        this.user = user;
        this.reservedAt = reservedAt;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public ZonedDateTime getReservedAt() {
        return reservedAt;
    }

    public void setReservedAt(ZonedDateTime reservedAt) {
        this.reservedAt = reservedAt;
    }

    public ZonedDateTime getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(ZonedDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
