package com.example.auction_system.Exception;

public class AuctionEndedException extends RuntimeException {
    public AuctionEndedException(String message) {
        super(message);
    }
}
