package com.kuz.design_pattern.structural.adapter.peg;

public class SquarePegAdapter extends RoundPeg{
    private SquarePeg peg;

    public SquarePegAdapter(SquarePeg squarePeg) {
        this.peg = squarePeg;
    }

    @Override
    public double getRadius(){
        double result;
        result =(Math.sqrt(Math.pow((peg.getWidth() / 2), 2) * 2));
        return result;
    }
}
