package com.lhz.headfirst.pattern.decorator.decorators;

import com.lhz.headfirst.pattern.decorator.Beverage;
import com.lhz.headfirst.pattern.decorator.CondimentDecorator;

public class Mocha extends CondimentDecorator {
    public Mocha(Beverage beverage) {
        this.beverage = beverage;
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Mocha";
    }

    @Override
    public double cost() {
        return beverage.cost() + .20;
    }
}
