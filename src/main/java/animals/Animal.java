package animals;

import food.Food;
import food.WrongFoodException;
import model.Size;

public abstract class Animal {
    private String name;
    protected int satiety;

    public Animal(String name) {
        this.name = name;
        this.satiety = 0;
    }

    public String getName() {
        return name;
    }

    public int getSatiety() {
        return satiety;
    }

    public abstract void eat(Food food) throws WrongFoodException;

    public abstract Size getSize();
}