package animals;

public class Wolf extends Carnivorous implements Run, Voice {
    public void run() {
        System.out.println("Волк бегает");
    }

    public String getVoice() {
        return "ууу";
    }
}