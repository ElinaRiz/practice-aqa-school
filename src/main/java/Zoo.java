import animals.Kotik;

import animals.*;
import employee.Worker;
import food.*;
import model.*;

public class Zoo {
    private static Aviary<Carnivorous> carnivorousAviary = new Aviary<>(Size.MEDIUM);
    private static Aviary<Herbivore> herbivoreAviary = new Aviary<>(Size.LARGE);

    public static void main(String[] args) {
        fillCarnivorousAviary();
        fillHerbivoreAviary();

        Kotik kotik = new Kotik("Котик1");
        Fish fish = (Fish) getCarnivorous("Рыба1");
        Wolf wolf = new Wolf("Волк1");
        Duck duck = new Duck("Утка1");
        Cow cow = (Cow) getHerbivore("Корова1");
        Horse horse = (Horse) getHerbivore("Лошадь1");

        Worker worker = new Worker();
        Grass grass = new Grass();
        Meat meat = new Meat();

        worker.feed(duck, grass);
        worker.feed(duck, meat);
        worker.feed(cow, grass);
        worker.feed(cow, meat);
        worker.feed(horse, grass);
        worker.feed(horse, meat);
        worker.feed(fish, meat);
        worker.feed(fish, grass);
        worker.feed(kotik, meat);
        worker.feed(kotik, grass);
        worker.feed(wolf, meat);
        worker.feed(wolf, grass);

        System.out.println();

        worker.getVoice(duck);
        worker.getVoice(cow);
        worker.getVoice(horse);
        //worker.getVoice(fish);
        worker.getVoice(kotik);
        worker.getVoice(wolf);

        System.out.println();

        Swim[] pond = createPond();
        for (Swim animal : pond) {
            animal.swim();
        }
    }

    private static void fillCarnivorousAviary() {
        carnivorousAviary.addAnimal(new Fish("Рыба1"));
        carnivorousAviary.addAnimal(new Fish("Рыба2"));
        carnivorousAviary.addAnimal(new Fish("Рыба3"));
        //carnivorousAviary.addAnimal(new Wolf("Волк1"));
        //carnivorousAviary.addAnimal(new Cow("Корова"));
    }

    private static void fillHerbivoreAviary() {
        //herbivoreAviary.addAnimal(new Duck("Утка1"));
        herbivoreAviary.addAnimal(new Cow("Корова1"));
        herbivoreAviary.addAnimal(new Cow("Корова2"));
        herbivoreAviary.addAnimal(new Horse("Лошадь1"));
        //herbivoreAviary.addAnimal(new Kotik("Котик"));
    }

    private static Carnivorous getCarnivorous(String name) {
        return carnivorousAviary.getAnimal(name);
    }

    private static Herbivore getHerbivore(String name) {
        return herbivoreAviary.getAnimal(name);
    }

    public static Swim[] createPond() {
        return new Swim[]{ new Duck("Утка_1"), new Fish("Рыба_1"), new Fish("Рыба_2"), new Fish("Рыба_3") };
    }
}