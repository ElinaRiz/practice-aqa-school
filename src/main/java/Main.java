import model.Calculator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String[] params = readParams();
        System.out.println(Calculator.execute(params));
    }

    private static String[] readParams() {
        Scanner in = new Scanner(System.in);
        String operator = in.nextLine();
        String a = in.nextLine();
        String b = in.nextLine();

        return new String[]{operator, a, b};
    }
}
