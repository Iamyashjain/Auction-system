package com.example.auction_system.Exception;

public class BidNotAllowedException extends RuntimeException {
    public BidNotAllowedException(String message) {
        super(message);
    }
}
