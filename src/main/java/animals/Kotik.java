package animals;

public class Kotik extends Carnivorous implements Run, Voice {
    public Kotik(int satiety) {
        super(satiety);
    }

    public void run() {
        satiety--;
        System.out.printf("Котик бегает (cытость=%d)\n", satiety);
    }

    public String getVoice() {
        return "мяу";
    }
}