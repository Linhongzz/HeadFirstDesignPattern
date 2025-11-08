package com.lhz.headfirst.pattern.strategy.custom;

/**
 * 橡皮鸭 不会飞
 */
public class RubberDuck extends Duck{

    @Override
    public void display() {
        System.out.println("Rubber duck display");
    }
}
