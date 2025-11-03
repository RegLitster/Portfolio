package com.pluralsight;

public class Jewelry extends FixedAsset {
   protected double karat;

    public Jewelry(double marketValue, String name, double karat) {
        super(marketValue, name);
        this.karat = karat;
    }

    @Override
    protected double getValue(){
        return marketValue;
    }


}
