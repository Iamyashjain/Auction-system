package com.example.auction_system.service;

public class FixedIncrementStrategy implements BidIncrementStrategy {

    private final double increment = 5.0; // Fixed increment value
    @Override
    public double minIncrement(double currentPrice) {
        return increment;
    }


}
