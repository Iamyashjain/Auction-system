package com.example.auction_system.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Auction {

    @Id
    String auctionId;
    String itemId;
    String sellerId;
    String highestBidderId;
    double highestMax;
    double currentPrice;
    int endTime;
    AuctionStatus status;

    public Auction() {

    }

    @Override
    public String toString() {
        return "Auction{" +
                "auctionId='" + auctionId + '\'' +
                ", itemId='" + itemId + '\'' +
                ", sellerId='" + sellerId + '\'' +
                ", highestBidderId='" + highestBidderId + '\'' +
                ", highestMax=" + highestMax +
                ", currentPrice=" + currentPrice +
                ", endTime=" + endTime +
                ", status=" + status +
                '}';
    }

    public Auction(String auctionId, double currentPrice, int endTime,String itemId, String sellerId) {
        this.auctionId = auctionId;
        this.currentPrice = currentPrice;
        this.endTime = endTime;
        this.highestBidderId = null;
        this.highestMax = 0.0;
        this.itemId = itemId;
        this.sellerId = sellerId;
        this.status = AuctionStatus.ACTIVE;
    }

    public String getAuctionId() {
        return auctionId;
    }

    public void setAuctionId(String auctionId) {
        this.auctionId = auctionId;
    }

    public double getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(double currentPrice) {
        this.currentPrice = currentPrice;
    }

    public int getEndTime() {
        return endTime;
    }

    public void setEndTime(int endTime) {
        this.endTime = endTime;
    }

    public String getHighestBidderId() {
        return highestBidderId;
    }

    public void setHighestBidderId(String highestBidderId) {
        this.highestBidderId = highestBidderId;
    }

    public double getHighestMax() {
        return highestMax;
    }

    public void setHighestMax(double highestMax) {
        this.highestMax = highestMax;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getSellerId() {
        return sellerId;
    }

    public void setSellerId(String sellerId) {
        this.sellerId = sellerId;
    }

    public AuctionStatus getStatus() {
        return status;
    }

    public void setStatus(AuctionStatus status) {
        this.status = status;
    }
}
