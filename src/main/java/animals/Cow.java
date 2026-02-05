package animals;

public class Cow extends Herbivore implements Run, Voice {
    public Cow(int satiety) {
        super(satiety);
    }

    public void run() {
        satiety--;
        System.out.printf("Корова бегает (cытость=%d)\n", satiety);
    }

    public String getVoice() {
        return "муу";
    }
}