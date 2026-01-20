package edu.icet.service.strategy;

public interface PriceStrategy {
    Double calculatePrice(Double basePrice, boolean isHighDemand);
}