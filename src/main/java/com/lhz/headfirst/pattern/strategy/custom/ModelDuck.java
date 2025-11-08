package com.lhz.headfirst.pattern.strategy.custom;

import com.lhz.headfirst.pattern.strategy.behavior.FlyNoWay;
import com.lhz.headfirst.pattern.strategy.behavior.Quack;

public class ModelDuck extends Duck {
    public ModelDuck() {
        flyBehavior = new FlyNoWay();
        quackBehavior = new Quack();
    }

    @Override
    public void display() {
        System.out.println("I'm a model duck!");
    }
}
