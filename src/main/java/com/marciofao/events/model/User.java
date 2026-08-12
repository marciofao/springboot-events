package com.marciofao.events.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="tbl_user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="user_id")
    private Integer userId;

    @Column(name="user_name", length = 255, nullable = false)
    private String name;

    @Column(name="user_email", length = 255, nullable = false, unique = true)
    private String email;

    private List<Session> sessions;

    @ManyToMany(mappedBy = "user")
    public List<Session> getSessions() {
        return sessions;
    }

    public void setSessions(List<Session> sessions) {
        this.sessions = sessions;
    }

    public Integer getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


}
