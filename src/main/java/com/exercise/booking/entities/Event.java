package com.exercise.booking.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;

@Entity
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String title;
    private String description;
    private LocalDateTime dateTime;
    private int maxSeats;

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL)
    private ArrayList<Reservation> reservations = new ArrayList<>();

    public Event(String title, String description, LocalDateTime dateTime, int maxSeats, ArrayList<Reservation> reservations) {
        this.title = title;
        this.description = description;
        this.dateTime = dateTime;
        this.maxSeats = maxSeats;
        this.reservations = reservations;
    }

    public Event() {}

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public int getMaxSeats() {
        return maxSeats;
    }

    public void setMaxSeats(int maxSeats) {
        this.maxSeats = maxSeats;
    }

    public ArrayList<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(ArrayList<Reservation> reservations) {
        this.reservations = reservations;
    }
}