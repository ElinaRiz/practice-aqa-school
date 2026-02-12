package animals;

import model.Size;

public class Wolf extends Carnivorous implements Run, Voice {
    public Wolf(String name) {
        super(name);
    }

    public void run() {
        System.out.println("Волк бегает");
    }

    public String getVoice() {
        return "ууу";
    }

    public Size getSize() {
        return Size.LARGE;
    }
}