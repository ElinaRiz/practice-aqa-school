package animals;

public class Kotik extends Carnivorous implements Run, Voice {
    public void run() {
        System.out.println("Котик бегает");
    }

    public String getVoice() {
        return "мяу";
    }
}