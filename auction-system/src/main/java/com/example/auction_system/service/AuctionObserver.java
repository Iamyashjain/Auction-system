package com.example.auction_system.service;

import com.example.auction_system.entity.Bid;

public interface AuctionObserver {

    void onBidPlaced(Bid bid, double newPrice);
    void onBidRejected(String bidderId, String auctionId, String reason);
    void onAuctionEnded(String auctionId, String winnerId, double finalPrice);
    void onAuctionExtended(String auctionId, int newEndTime);
}
