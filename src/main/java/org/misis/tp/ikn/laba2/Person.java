package org.misis.tp.ikn.laba2;

public class Person {

    private Pet pet;
    private final String name;

    public Person(Pet pet, String name) {
        this.pet = pet;
        this.name = name;
    }

    public void setPet(Pet pet) {
        this.pet = pet;
    }

    public void getPetInfo() {
        System.out.println("--------------------");
        System.out.printf("Pet for %s is named %s%n", name, pet.getName());
        System.out.println("And it sounds like this:");
        pet.makeNoise();
        System.out.println("--------------------");
    }
}