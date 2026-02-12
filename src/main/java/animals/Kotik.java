package animals;

import model.Size;

public class Kotik extends Carnivorous implements Run, Voice {
    public Kotik(String name) {
        super(name);
    }

    public void run() {
        System.out.println("Котик бегает");
    }

    public String getVoice() {
        return "мяу";
    }

    public Size getSize() {
        return Size.SMALL;
    }
}