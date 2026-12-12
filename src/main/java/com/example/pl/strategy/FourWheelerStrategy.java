package com.example.pl.strategy;

import com.example.pl.model.PriceStrategyType;

public class FourWheelerStrategy implements PriceStrategy{
    @Override
    public PriceStrategyType getType() {
        return PriceStrategyType.FOUR_WHEELER;
    }

    @Override
    public int calculate(int duration) {
        return duration * 20;
    }
}
