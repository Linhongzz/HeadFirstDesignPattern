package com.lhz.headfirst.pattern.strategy;

import com.lhz.headfirst.pattern.strategy.behavior.FlyRocketPowered;
import com.lhz.headfirst.pattern.strategy.custom.Duck;
import com.lhz.headfirst.pattern.strategy.custom.MallardDuck;
import com.lhz.headfirst.pattern.strategy.custom.ModelDuck;
import com.lhz.headfirst.pattern.strategy.custom.RedheadDuck;

public class MiniDuckSimulator {
    public static void main(String[] args) {
        Duck mallard= new MallardDuck();
        mallard.performQuack();
        mallard.performFly();

        Duck model= new ModelDuck();
        model.performFly();
        model.setFlyBehavior(new FlyRocketPowered());
        model.performFly();

        Duck redDuck= new RedheadDuck();
        redDuck.performQuack();
        redDuck.performFly();

    }
}
