package org.misis.tp.ikn.laba2;

public class Main {

    public static void main(String[] args) {
        Parrot parrot = new Parrot("Kesha");
        Turtle turtle = new Turtle("Zavala");

        Person jack = new Person(parrot, "Jack");
        Person john = new Person(turtle, "John");

        jack.getPetInfo();
        john.getPetInfo();
    }
}