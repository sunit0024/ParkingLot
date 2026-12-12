package com.example.pl.strategy;

import com.example.pl.model.PriceStrategyType;

public interface PriceStrategy {
    PriceStrategyType getType();

    int calculate(int duration);
}
