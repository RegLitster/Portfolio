package com.pluralsight;

public abstract class FixedAsset {
   protected String name;
   protected double marketValue;

    public FixedAsset(double marketValue, String name) {
        this.marketValue = marketValue;
        this.name = name;
    }

    protected double getValue(){
        return marketValue;
    }
}
