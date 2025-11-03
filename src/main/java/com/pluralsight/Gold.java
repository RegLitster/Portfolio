package com.pluralsight;

public class Gold extends FixedAsset{
    protected double weight;

    public Gold(double marketValue, String name, double weight) {
        super(marketValue, name);
        this.weight = weight;
    }

    @Override
    protected double getValue(){
        return marketValue;
    }
}
