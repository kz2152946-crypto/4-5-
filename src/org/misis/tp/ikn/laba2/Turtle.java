package org.misis.tp.ikn.laba2;

public class Turtle extends Animal {

    public Turtle(String name) {
        super(name);
    }

    @Override
    public void makeNoise() {
        System.out.println("" +
                "  _____     ____\n" +
                " /      \\  |  o | \n" +
                "|        |/ ___\\| \n" +
                "|_________/     \n" +
                "|_|_| |_|_|");
    }
}