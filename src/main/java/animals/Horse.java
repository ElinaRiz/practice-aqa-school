package animals;

import model.Size;

public class Horse extends Herbivore implements Run, Voice {
    public Horse(String name) {
        super(name);
    }

    public void run() {
        System.out.println("Лошадь бегает");
    }

    public String getVoice() {
        return "игого";
    }

    public Size getSize() {
        return Size.LARGE;
    }
}