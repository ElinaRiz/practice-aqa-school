import animals.Kotik;

public class Application {
    public static void main(String[] args) {
        Kotik kotik1 = new Kotik("Пушок", "мяу", 2, 4);
        Kotik kotik2 = new Kotik();
        kotik2.setName("Рыжик");
        kotik2.setVoice("мяуо");
        kotik2.setSatiety(3);
        kotik2.setWeight(5);

        String[] day = kotik1.liveAnotherDay();
        for (String hour : day) {
            System.out.println(hour);
        }

        System.out.println("Имя kotik2: " + kotik2.getName());
        System.out.println("Вес kotik2: " + kotik2.getWeight());

        System.out.println("Голоса kotik1 и kotik2 одинаковые: " + compareVoice(kotik1, kotik2));
        System.out.println("Количество котиков: " + Kotik.getCount());
    }

    public static boolean compareVoice(Kotik k1, Kotik k2) {
        return k1.getVoice().equals(k2.getVoice());
    }
}