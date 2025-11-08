package com.lhz.headfirst.pattern.decorator;

public abstract class CondimentDecorator extends Beverage {
    protected Beverage beverage;

    public abstract String getDescription();
    public Size getSize(){
       return beverage.getSize();
    }
}
