package animals;

import food.*;

public abstract class Carnivorous extends Animal {
    public Carnivorous(String name) {
        super(name);
    }

    public void eat(Food food) throws WrongFoodException {
        if (food instanceof Meat) {
            satiety += food.getEnergy();
            System.out.printf("%s поел %s (cытость=%d)\n", getClass().getSimpleName(), food.getClass().getSimpleName(), satiety);
        } else
            throw new WrongFoodException(getClass().getSimpleName() + " не ест " + food.getClass().getSimpleName());
    }
}