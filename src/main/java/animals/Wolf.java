package animals;

public class Wolf extends Carnivorous implements Run, Voice {
    public Wolf(int satiety) {
        super(satiety);
    }

    public void run() {
        satiety--;
        System.out.printf("Волк бегает (cытость=%d)\n", satiety);
    }

    public String getVoice() {
        return "ууу";
    }
}