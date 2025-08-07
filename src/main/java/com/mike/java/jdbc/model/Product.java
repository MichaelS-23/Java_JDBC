package com.mike.java.jdbc.model;

import java.util.Date;

public class Product {

    private Long id;
    private String name;
    private Integer price;
    private Date createAt;


    public Product( Long id, String name, Integer price, Date createAt) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.createAt = createAt;
    }

    public Product() {
    }

    @Override
    public String toString() {
        return id +
                "|" +
                name +
                "|" +
                price +
                "|" +
                createAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public Date getCreateAt() {
        return createAt;
    }

    public void setCreateAt(Date createAt) {
        this.createAt = createAt;
    }
}
