package org.misis.tp.ikn.laba2;

public class Parrot extends Animal {

    public Parrot(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        System.out.println("" +
                "         /////\n" +
                "     (  - v -  )\n" +
                "  (   )      (    ) \n" +
                "       v.   v");
    }
}