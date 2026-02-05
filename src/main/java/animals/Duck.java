package animals;

public class Duck extends Herbivore implements Run, Swim, Fly, Voice {
    public Duck(int satiety) {
        super(satiety);
    }

    public void run() {
        satiety--;
        System.out.printf("Утка бегает (cытость=%d)\n", satiety);
    }

    public void swim() {
        satiety--;
        System.out.printf("Утка плавает (cытость=%d)\n", satiety);
    }

    public void fly() {
        satiety--;
        System.out.printf("Утка летает (cытость=%d)\n", satiety);
    }

    public String getVoice() {
        return "кря";
    }
}