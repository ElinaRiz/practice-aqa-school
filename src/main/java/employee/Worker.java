package employee;

import animals.Animal;
import animals.Voice;
import food.Food;
import food.WrongFoodException;

public class Worker {
    public void feed(Animal animal, Food food) {
        try {
            System.out.println("Рабочий кормит " + animal.getClass().getSimpleName());
            animal.eat(food);
        } catch (WrongFoodException e) {
            e.printStackTrace();
        }
    }

    public void getVoice(Voice animal) {
        System.out.printf("Голос %s: %s\n", animal.getClass().getSimpleName(), animal.getVoice());
    }
}