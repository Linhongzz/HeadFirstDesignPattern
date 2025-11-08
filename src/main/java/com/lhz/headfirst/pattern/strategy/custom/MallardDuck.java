package com.lhz.headfirst.pattern.strategy.custom;

import com.lhz.headfirst.pattern.strategy.behavior.FlyWithWings;
import com.lhz.headfirst.pattern.strategy.behavior.Quack;

public class MallardDuck extends Duck {
    public MallardDuck() {
        quackBehavior = new Quack();
        flyBehavior = new FlyWithWings();
    }

    @Override
    public void display() {
        System.out.println("i'm a real Mallard Duck!");
    }
}
