import animals.Kotik;

import animals.*;
import employee.Worker;
import food.*;

public class Zoo {
    public static void main(String[] args) {
        Duck duck = new Duck(2);
        Cow cow = new Cow(3);
        Horse horse = new Horse(4);
        Fish fish = new Fish(3);
        Kotik kotik = new Kotik(2);
        Wolf wolf = new Wolf(5);

        Grass grass = new Grass();
        Meat meat = new Meat();

        Worker worker = new Worker();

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

    public static Swim[] createPond() {
        return new Swim[]{ new Duck(3), new Fish(2), new Fish(1), new Fish(2) };
    }
}