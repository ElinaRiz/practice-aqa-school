package animals;

import model.Size;

public class Cow extends Herbivore implements Run, Voice {
    public Cow(String name) {
        super(name);
    }

    public void run() {
        System.out.println("Корова бегает");
    }

    public String getVoice() {
        return "муу";
    }

    public Size getSize() {
        return Size.LARGE;
    }
}