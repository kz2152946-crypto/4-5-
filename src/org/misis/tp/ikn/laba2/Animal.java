package org.misis.tp.ikn.laba2;

public abstract class Animal implements Pet {
    private final String name;

    public Animal(String name) {
        this.name = name;
    }

    public void makeNoise() {};

    public String getName() {
        return this.name;
    }
}