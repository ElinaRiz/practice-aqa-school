package animals;

public class Cow extends Herbivore implements Run, Voice {
    public void run() {
        System.out.println("Корова бегает");
    }

    public String getVoice() {
        return "муу";
    }
}