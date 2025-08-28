package com.kuz.design_pattern.structural.adapter.peg;

public class SquarePeg {
    private double width;

    public SquarePeg(double width) {
        this.width = width;
    }

    public double getWidth() {
        return width;
    }

    public double getSquare(){
        double result;
        result = width * width;
        return result;
    }
}
