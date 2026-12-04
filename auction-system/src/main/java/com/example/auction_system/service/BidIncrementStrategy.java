package com.example.auction_system.service;

public interface BidIncrementStrategy {
    double minIncrement(double currentPrice);
}
