package com.pluralsight;

public class House extends FixedAsset {
    protected int yearBuilt;
    protected int squareFoot;
    protected int bedRooms;

    public House(double marketValue, String name, int yearBuilt, int squareFoot, int bedRooms) {
        super(marketValue, name);
        this.yearBuilt = yearBuilt;
        this.squareFoot = squareFoot;
        this.bedRooms = bedRooms;
    }

    @Override
    protected double getValue(){
        return marketValue;
    }
}
