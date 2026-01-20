package edu.icet.service.strategy;

public class RegularPriceStrategy implements PriceStrategy {
    public Double calculatePrice(Double basePrice, boolean isHighDemand) {
        return basePrice;
    }
}