package com.example.pl.strategy;

import com.example.pl.exception.NotFoundException;
import com.example.pl.model.PriceStrategyType;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PriceStrategyFactory {
    private final Map<PriceStrategyType, PriceStrategy> strategyMap = new HashMap<>();

    public PriceStrategyFactory(List<PriceStrategy> priceStrategies){
        for(PriceStrategy priceStrategy : priceStrategies)
            strategyMap.put(priceStrategy.getType(), priceStrategy);
    }

    public PriceStrategy getStrategy(PriceStrategyType type){
        if(!strategyMap.containsKey(type))
            throw new NotFoundException("Price strategy not found: " + type);

        return strategyMap.get(type);
    }
}
