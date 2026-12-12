package com.example.pl.strategy;

import com.example.pl.model.PriceStrategyType;

public class TwoWheelerStrategy implements PriceStrategy{
    @Override
    public PriceStrategyType getType() {
        return PriceStrategyType.TWO_WHEELER;
    }

    @Override
    public int calculate(int duration) {
        return duration * 10;
    }
}
