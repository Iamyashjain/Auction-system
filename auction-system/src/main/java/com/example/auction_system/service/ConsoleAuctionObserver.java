package com.example.auction_system.service;

import com.example.auction_system.entity.Bid;

public class ConsoleAuctionObserver implements AuctionObserver{
    @Override
    public void onBidPlaced(Bid bid, double newPrice) {
        System.out.println("Bid placed: " + bid.toString() + ", New Price: " + newPrice);
    }

    @Override
    public void onBidRejected(String bidderId, String auctionId, String reason) {
        System.out.println("Bid rejected for bidder: " + bidderId + ", Auction: " + auctionId + ", Reason: " + reason);
    }

    @Override
    public void onAuctionEnded(String auctionId, String winnerId, double finalPrice) {
        System.out.println("Auction ended: " + auctionId + ", Winner: " + winnerId + ", Final Price: " + finalPrice);
    }

    @Override
    public void onAuctionExtended(String auctionId, int newEndTime) {
        System.out.println("Auction extended: " + auctionId + ", New End Time: " + newEndTime);
    }
}
