package com.quickserve.entity;

import jakarta.persistence.*;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String phone;
    private String service;
    private String date;
    private String address;

    public Booking() {}

    public Booking(String name,String phone,String service,String date,String address){
        this.name=name;
        this.phone=phone;
        this.service=service;
        this.date=date;
        this.address=address;
    }

    public Long getId(){ return id; }

    public String getName(){ return name; }
    public void setName(String name){ this.name=name; }

    public String getPhone(){ return phone; }
    public void setPhone(String phone){ this.phone=phone; }

    public String getService(){ return service; }
    public void setService(String service){ this.service=service; }

    public String getDate(){ return date; }
    public void setDate(String date){ this.date=date; }

    public String getAddress(){ return address; }
    public void setAddress(String address){ this.address=address; }
}