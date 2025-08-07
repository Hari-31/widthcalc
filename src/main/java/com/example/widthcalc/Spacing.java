package com.example.widthcalc;

public class Spacing {
	public final double left;
    public final double width;
    public final double right;

    public Spacing(double left, double width, double right) {
        this.left = left;
        this.width = width;
        this.right = right;
    }

    public double total() {
        return left + width + right;
    }

}
