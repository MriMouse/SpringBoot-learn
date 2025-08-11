package com.xys.pojo;

import org.springframework.stereotype.Component;

@Component
public class Dog {
    private String name;
    private int age;

    public Dog(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public Dog() {
        this.name = "Buddy";
        this.age = 3;
    }

    public static String bark() {
        return "Woof! (Static method)";
    }

    public String eat() {
        return "Dog is eating. (Member method)";
    }

    public int getAreaOfSquare(int sideLength) {
        return sideLength * sideLength;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAreaOfTriangle(int base, int height) {
        return (base * height) / 2;
    }

    public int getAreaOfTrapezoid(int base1, int base2, int height) {
        return ((base1 + base2) * height) / 2;
    }

    public int getSumOfSequence(){
        return 55;
    }
}
