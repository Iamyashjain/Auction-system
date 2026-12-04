package com.example.auction_system.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;


@Entity
public class Item {
    @Id
    String itemId;
    String title;
    double startingPrice;

    @Override
    public String toString() {
        return "Item{" +
                "itemId='" + itemId + '\'' +
                ", title='" + title + '\'' +
                ", startingPrice=" + startingPrice +
                '}';
    }

    public Item() {

    }

    public Item(String itemId, double startingPrice, String title) {
        this.itemId = itemId;
        this.startingPrice = startingPrice;
        this.title = title;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public double getStartingPrice() {
        return startingPrice;
    }

    public void setStartingPrice(double startingPrice) {
        this.startingPrice = startingPrice;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
