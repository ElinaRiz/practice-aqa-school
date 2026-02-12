package animals;

import model.Size;

public class Fish extends Carnivorous implements Swim {
    public Fish(String name) {
        super(name);
    }

    public void swim() {
        System.out.println("Рыба плавает");
    }

    public Size getSize() {
        return Size.MEDIUM;
    }
}