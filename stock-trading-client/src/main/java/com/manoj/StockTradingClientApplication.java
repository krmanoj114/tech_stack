package com.manoj;

import com.manoj.service.StockClientService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StockTradingClientApplication {

	private StockClientService stockClientService;

	public StockTradingClientApplication(StockClientService stockClientService) {
		this.stockClientService = stockClientService;
	}

	public static void main(String[] args) {
		SpringApplication.run(StockTradingClientApplication.class, args);
	}


	public void run(String... args) throws Exception {
		System.out.println("Grpc client response : "+stockClientService.getStockPrice("AAPL"));
	}

}
