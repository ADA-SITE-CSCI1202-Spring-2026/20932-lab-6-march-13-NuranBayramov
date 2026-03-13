package task4;

import java.util.*;

public class Animal{
    String animalName;
    String ownerName;
    int age;
    public Animal(String animalName, String ownerName, int age){
        this.animalName=animalName;
        this.ownerName=ownerName;
        setAge(age);
    }
    void setAnimalName(String animalName){
        this.animalName=animalName;
    }
    void setOwnerName(String ownerName){
        this.ownerName=ownerName;
    }
    void setAge(int age){
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
        this.age=age;
    }
    String getAnimalName(String animalName){
        return animalName;
    }
    String getOwnerName(String ownerName){
        return ownerName;
    }
    int getAge(int age){
        return age;
    }

    @Override
    public String toString() {
        return "Name: " + animalName + ", Owner: " + ownerName + ", Age: " + age;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Animal)) return false;

        Animal other = (Animal) obj;

        return age == other.age &&
                Objects.equals(animalName, other.animalName) &&
                Objects.equals(ownerName, other.ownerName);
    }
}