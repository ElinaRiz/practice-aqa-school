import animals.Kotik;

import animals.*;
import employee.Worker;
import food.*;

public class Zoo {
    public static void main(String[] args) {
        Duck duck = new Duck();
        Cow cow = new Cow();
        Horse horse = new Horse();
        Fish fish = new Fish();
        Kotik kotik = new Kotik();
        Wolf wolf = new Wolf();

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
        return new Swim[]{ new Duck(), new Fish(), new Fish(), new Fish() };
    }
}