package animals;

public class Fish extends Carnivorous implements Swim {
    public Fish(int satiety) {
        super(satiety);
    }

    public void swim() {
        satiety--;
        System.out.printf("Рыба плавает (cытость=%d)\n", satiety);
    }
}