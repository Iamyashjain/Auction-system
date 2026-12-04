package com.example.auction_system.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Bid {

    @Id
    String bidId;
    String auctionId;
    String bidderId;
    double maxAmount;

    public Bid() {

    }

    @Override
    public String toString() {
        return "Bid{" +
                "auctionId='" + auctionId + '\'' +
                ", bidId='" + bidId + '\'' +
                ", bidderId='" + bidderId + '\'' +
                ", maxAmount=" + maxAmount +
                '}';
    }

    public Bid(String auctionId, String bidderId, String bidId, double maxAmount) {
        this.auctionId = auctionId;
        this.bidderId = bidderId;
        this.bidId = bidId;
        this.maxAmount = maxAmount;
    }

    public String getAuctionId() {
        return auctionId;
    }

    public void setAuctionId(String auctionId) {
        this.auctionId = auctionId;
    }

    public String getBidderId() {
        return bidderId;
    }

    public void setBidderId(String bidderId) {
        this.bidderId = bidderId;
    }

    public String getBidId() {
        return bidId;
    }

    public void setBidId(String bidId) {
        this.bidId = bidId;
    }

    public double getMaxAmount() {
        return maxAmount;
    }

    public void setMaxAmount(double maxAmount) {
        this.maxAmount = maxAmount;
    }
}
