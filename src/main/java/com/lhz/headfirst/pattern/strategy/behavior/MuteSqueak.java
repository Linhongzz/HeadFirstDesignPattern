package com.lhz.headfirst.pattern.strategy.behavior;

public class MuteSqueak implements QuackBehavior
{
    @Override
    public void quack() {
        System.out.println("MuteSqueak");
    }
}
