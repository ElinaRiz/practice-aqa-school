package animals;

public class Horse extends Herbivore implements Run, Voice {
    public Horse(int satiety) {
        super(satiety);
    }

    public void run() {
        satiety--;
        System.out.printf("Лошадь бегает (cытость=%d)\n", satiety);
    }

    public String getVoice() {
        return "игого";
    }
}