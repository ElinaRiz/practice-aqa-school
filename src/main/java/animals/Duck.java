package animals;

public class Duck extends Herbivore implements Run, Swim, Fly, Voice {
    public void run() {
        System.out.println("Утка бегает");
    }

    public void swim() {
        System.out.println("Утка плавает");
    }

    public void fly() {
        System.out.println("Утка летает");
    }

    public String getVoice() {
        return "кря";
    }
}