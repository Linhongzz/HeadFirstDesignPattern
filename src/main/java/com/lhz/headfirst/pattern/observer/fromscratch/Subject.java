package com.lhz.headfirst.pattern.observer.fromscratch;

public interface Subject {
    public void registerObserver(Observer observer);

    public void removeObserver(Observer observer);

    public void notifyObservers();
}
