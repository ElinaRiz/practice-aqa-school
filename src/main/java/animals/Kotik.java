package animals;

public class Kotik {
    // 2. Создать класс Kotik
    private String name;
    private String voice;
    private int satiety;
    private int weight;

    private static int count;
    //4. Создайте константу METHODS
    private static final int METHODS = 5;

    public Kotik(String name, String voice, int satiety, int weight) {
        this.name = name;
        this.voice = voice;
        this.satiety = satiety;
        this.weight = weight;
        count++;
    }

    public Kotik() {
        count++;
    }

    // 3. Создать 5 методов поведения животного
    public boolean play() {
        return doAction("играл");
    }

    public boolean sleep() {
        return doAction("спал");
    }

    public boolean wash() {
        return doAction("умывался");
    }

    public boolean walk() {
        return doAction("гулял");
    }

    public boolean hunt() {
        return doAction("охотился");
    }

    private boolean doAction(String action) {
        if (satiety > 0) {
            System.out.println(name + " " + action);
            satiety--;
            return true;
        } else {
            System.out.println(name + " голоден");
            return false;
        }
    }

    // 5. Сделать три перегрузки метода eat()
    public void eat(int satiety) {
        this.satiety += satiety;
    }

    public void eat(int satiety, String food) {
        this.satiety += satiety;
        System.out.println(name + " ел " + food);
    }

    public void eat() {
        eat(5, "рыбку");
    }

    // 6. Создать в классе Kotik метод liveAnotherDay()
    public String[] liveAnotherDay() {
        String[] hours = new String[24];

        for (int i = 0; i < hours.length; i++) {
            int action = (int) (Math.random() * METHODS) + 1;
            boolean done = false;
            String actionName = "";

            switch (action) {
                case 1:
                    done = play();
                    actionName = "играл";
                    break;
                case 2:
                    done = sleep();
                    actionName = "спал";
                    break;
                case 3:
                    done = wash();
                    actionName = "умывался";
                    break;
                case 4:
                    done = walk();
                    actionName = "гулял";
                    break;
                case 5:
                    done = hunt();
                    actionName = "охотился";
                    break;
            }

            if (!done) {
                eat();
                actionName = "ел";
            }

            hours[i] = i + " - " + actionName;
        }
        return hours;
    }

    // 7. Для доступа к переменным из других классов создать getters и setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getVoice() {
        return voice;
    }

    public void setVoice(String voice) {
        this.voice = voice;
    }

    public int getSatiety() {
        return satiety;
    }

    public void setSatiety(int satiety) {
        this.satiety = satiety;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public static int getCount() {
        return count;
    }
}