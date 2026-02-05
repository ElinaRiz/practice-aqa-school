package animals;

import food.Food;

public abstract class Animal {
    protected int satiety;

    public Animal() {
        this.satiety = 0;
    }

    public int getSatiety() {
        return satiety;
    }

    public abstract void eat(Food food);
}