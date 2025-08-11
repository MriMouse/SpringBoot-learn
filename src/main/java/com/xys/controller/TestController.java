package com.xys.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import com.xys.pojo.Dog;

@RestController
public class TestController {

    @Autowired
    private Dog dog;

    @GetMapping("/test")
    public String test() {
        String staticBark = Dog.bark();
        String memberEat = dog.eat();

        Dog dog_test = new Dog(5, "Max");
        String staticBarkTest = Dog.bark();
        String memberEatTest = dog_test.eat();

        String result = "Static Method: " + staticBark + "<br>Member Method: " + memberEat + "<br><br>";
        result += "Construction method with parameters - <br>Static Method: " + staticBarkTest + "<br>Member Method: " + memberEatTest;
        result += "<br><br>Dog starts computing:<br>";
        result += "Area of Square (side length 4): " + dog.getAreaOfSquare(4) + "<br>";
        result += "Area of Triangle (base 4, height 5): " + dog.getAreaOfTriangle(4, 5) + "<br>";
        result += "Area of Trapezoid (base1 4, base2 6, height 5): " + dog.getAreaOfTrapezoid(4, 6, 5) + "<br>";
        result += "Sum of first 10 natural numbers: " + dog.getSumOfSequence() + "<br>";

        return result;
    }
}
