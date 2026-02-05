package animals;

public class Horse extends Herbivore implements Run, Voice {
    public void run() {
        System.out.println("Лошадь бегает");
    }

    public String getVoice() {
        return "игого";
    }
}