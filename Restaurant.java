package com.klef.fsad.exam;

import jakarta.persistence.*;

@Entity
@Table(name="restaurant")
public class Restaurant
{
    @Id
    private int id;

    private String name;
    private String date;
    private String status;
    private String location;
    private String type;

    public Restaurant()
    {

    }

    public Restaurant(int id, String name, String date, String status, String location, String type)
    {
        this.id = id;
        this.name = name;
        this.date = date;
        this.status = status;
        this.location = location;
        this.type = type;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}