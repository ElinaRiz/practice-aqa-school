package animals;

public class Fish extends Carnivorous implements Swim {
    public void swim() {
        System.out.println("Рыба плавает");
    }
}