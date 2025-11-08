package com.lhz.headfirst.pattern.decorator.decorators;

import com.lhz.headfirst.pattern.decorator.Beverage;
import com.lhz.headfirst.pattern.decorator.CondimentDecorator;

public class Soy extends CondimentDecorator {
    public Soy(Beverage beverage) {
        this.beverage = beverage;
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + ", Soy";
    }

    @Override
    public double cost() {
        double cost = 0;
        if (getSize() == Size.TALL) {
            cost = .1;
        } else if (getSize() == Size.GRAND) {
            cost = .15;
        } else if (getSize() == Size.VENTI) {
            cost = .2;

        }

        return beverage.cost() + cost;
    }
}
