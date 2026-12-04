package com.example.auction_system.factory;

public class AuctionIdFactory {

    private int auctionCounter = 0;
    private int bidCounter = 0;

    public String nextAuctionId() {
        auctionCounter++;
        return "AUC" + auctionCounter;
    }

    public String nextBidId() {
        bidCounter++;
        return "BID" + bidCounter;
    }

}
