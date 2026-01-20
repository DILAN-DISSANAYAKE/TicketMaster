package edu.icet.service.strategy;

public class VipPriceStrategy implements PriceStrategy {
    public Double calculatePrice(Double basePrice, boolean isHighDemand) {
        return isHighDemand ? basePrice : basePrice * 0.9;
    }
}