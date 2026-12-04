package com.example.auction_system;

import com.example.auction_system.entity.Auction;
import com.example.auction_system.entity.Item;
import com.example.auction_system.factory.AuctionIdFactory;
import com.example.auction_system.service.AuctionService;
import com.example.auction_system.service.ConsoleAuctionObserver;
import com.example.auction_system.service.FixedIncrementStrategy;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AuctionSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(AuctionSystemApplication.class, args);

		AuctionService auctionService = new AuctionService(new FixedIncrementStrategy());
		AuctionIdFactory auctionIdFactory = new AuctionIdFactory();
		auctionService.addObserver(new ConsoleAuctionObserver());

		String auctionId = auctionIdFactory.nextAuctionId();

		Auction auction = new Auction(auctionId,100.0,20,"101A","S1");
		auctionService.putAuction(auction);


		auctionService.placeBid(auctionId,"Alice",150,0,auctionIdFactory);
		auctionService.placeBid(auctionId,"Bob",120,1,auctionIdFactory);
		auctionService.placeBid(auctionId,"Carol",200,2,auctionIdFactory);

		try {
			auctionService.placeBid(auctionId, "Bob", 140, 3, auctionIdFactory);
		}
		catch (Exception e) {
			System.out.println("EXCEPTION: " + e.getMessage());
		}
		try {


			auctionService.placeBid(auctionId, "Dave", 250, 18, auctionIdFactory);
		}
		catch (Exception e) {
			System.out.println("EXCEPTION: " + e.getMessage());
		}
		try {
			auctionService.placeBid(auctionId, "Carol", 210.0, 25, auctionIdFactory);
		}
		catch (Exception e) {
			System.out.println("EXCEPTION: " + e.getMessage());
		}
		try {
			auctionService.placeBid(auctionId, "Bob", 500.0, 41, auctionIdFactory);
		} catch (Exception e) {
			System.out.println("Caught expected: " + e.getMessage());
		}















	}

}
