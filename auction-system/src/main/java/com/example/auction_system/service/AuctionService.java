package com.example.auction_system.service;

import com.example.auction_system.Exception.AuctionEndedException;
import com.example.auction_system.Exception.BidNotAllowedException;
import com.example.auction_system.Exception.InvalidAuctionException;
import com.example.auction_system.entity.Auction;
import com.example.auction_system.entity.Bid;
import com.example.auction_system.factory.AuctionIdFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AuctionService {


    Map<String, Auction> auctions = new HashMap<>();
    int Min_ANTI_TIME =5;
    int extend_TIME = 10;
    BidIncrementStrategy bidIncrementStrategy;

    public AuctionService(BidIncrementStrategy bidIncrementStrategy) {
        this.bidIncrementStrategy = bidIncrementStrategy;
    }

    List<AuctionObserver> observers = new ArrayList<>();


    public void putAuction(Auction auction) {
        auctions.put(auction.getAuctionId(), auction);
    }
    public void addObserver(AuctionObserver observer) {
        observers.add(observer);
    }


    public Bid placeBid(String auctionId, String bidderId, double maxAmount, int currentTime, AuctionIdFactory auctionIdFactory) {
        Auction auction = auctions.get(auctionId);

        if (auction == null) {
            throw new InvalidAuctionException("Auction with ID " + auctionId + " does not exist.");
        }
        if (auction.getEndTime() < currentTime) {
            throw new AuctionEndedException("Auction with ID " + auctionId + " has already ended.");
        }
        if (maxAmount <= auction.getCurrentPrice() + bidIncrementStrategy.minIncrement(auction.getCurrentPrice()))
        {
            throw new BidNotAllowedException("Bid amount must be greater than current price.");
        }


        String nextBidId = auctionIdFactory.nextAuctionId();
        Bid bid=new Bid(auctionId,bidderId,nextBidId,maxAmount);

        double increment = bidIncrementStrategy.minIncrement(auction.getCurrentPrice());
        if(auction.getHighestBidderId() == null)
        {
            auction.setHighestBidderId(bidderId);
            auction.setHighestMax(maxAmount);
            auction.setCurrentPrice(auction.getCurrentPrice() + increment);

        }
        else if(auction.getHighestMax() < maxAmount)
        {
            double newPrice = Math.min(maxAmount,(auction.getHighestMax() + increment));
            auction.setCurrentPrice(newPrice);
            auction.setHighestBidderId(bidderId);
            auction.setHighestMax(maxAmount);
        }
        else if(auction.getHighestMax() >= maxAmount)
        {
            double newPrice = Math.min(auction.getHighestMax(),(maxAmount + increment));
            auction.setCurrentPrice(newPrice);


        }

        for(AuctionObserver observer: observers)
        {
            observer.onBidPlaced(bid,auction.getCurrentPrice());
        }

        if(auction.getEndTime() -currentTime <= Min_ANTI_TIME)
        {
            auction.setEndTime(auction.getEndTime()+ extend_TIME);
            for(AuctionObserver observer: observers)
            {
                observer.onAuctionExtended(auctionId,auction.getEndTime());
            }
        }

        return bid;
    }
}
