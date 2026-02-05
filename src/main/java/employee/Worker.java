package employee;

import animals.Animal;
import animals.Voice;
import food.Food;

public class Worker {
    public void feed(Animal animal, Food food) {
        System.out.println("Рабочий кормит " + animal.getClass().getSimpleName());
        animal.eat(food);
    }

    public void getVoice(Voice animal) {
        System.out.printf("Голос %s: %s\n", animal.getClass().getSimpleName(), animal.getVoice());
    }
}