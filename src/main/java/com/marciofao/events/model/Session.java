package com.marciofao.events.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name="tbl_session")
public class Session {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    @Column(name="session_id")
    private Integer idSession;
    @Column(name="title",length = 255, nullable = false)
    private String title;
    @Column(name="start_date", nullable = false)
    private LocalDate startDate;
    @Column(name="start_time", nullable = false)
    private LocalTime startTime;
    @ManyToOne
    @JoinColumn(name="tbl_conference_id_conference", nullable = false)
    private Conference conference;

    @ManyToMany
    @JoinTable(
            name="tbl_subscription",
            joinColumns = @JoinColumn(name="session_id"),
            inverseJoinColumns = @JoinColumn(name="subscribed_user_id")
    )
    private List<User> users;

    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    public Integer getId() {
        return idSession;
    }

    public void setId(Integer id) {
        this.idSession = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public Conference getConference() {
        return conference;
    }

    public void setConference(Conference conference) {
        this.conference = conference;
    }
}