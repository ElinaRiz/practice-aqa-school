package animals;

import food.*;

public abstract class Herbivore extends Animal {
    public Herbivore(int satiety) {
        super(satiety);
    }

    public void eat(Food food) {
        if (food instanceof Grass) {
            satiety += food.getEnergy();
            System.out.printf("%s поел %s (cытость=%d)\n", getClass().getSimpleName(), food.getClass().getSimpleName(), satiety);
        } else
            System.out.printf("%s не ест %s\n", getClass().getSimpleName(), food.getClass().getSimpleName());
    }
}