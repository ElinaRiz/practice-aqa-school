package model;

public class Calculator {

    public static String execute(String[] params) {
        String operator = params[0];
        double value1;
        double value2;

        try {
            value1 = Double.parseDouble(params[1]);
            value2 = Double.parseDouble(params[2]);
        } catch (NumberFormatException e) {
            throw new CalculatorException("Неверный формат числа");
        }

        if (Double.isNaN(value1) || Double.isInfinite(value1) || Double.isNaN(value2) || Double.isInfinite(value2)) {
            throw new CalculatorException("Недопустимое число");
        }

        if (value1 > Integer.MAX_VALUE || value1 < Integer.MIN_VALUE || value2 > Integer.MAX_VALUE || value2 < Integer.MIN_VALUE) {
            throw new CalculatorException("Число вне диапазона Integer");
        }

        double result = calculate(operator, value1, value2);

        if (Double.isNaN(result) || Double.isInfinite(result)) {
            throw new CalculatorException("Недопустимый результат");
        }

        if (result > Integer.MAX_VALUE || result < Integer.MIN_VALUE) {
            throw new CalculatorException("Превышен порог значений");
        }
        return String.valueOf(result);
    }

    private static double calculate(String operator, double a, double b) {
        switch (operator) {
            case "+":
                return add(a, b);
            case "-":
                return subst(a, b);
            case "*":
                return mult(a, b);
            case "/":
                return div(a, b);
        }
        throw new CalculatorException("Неизвестный оператор");
    }

    private static double add(double a, double b) {
        return a + b;
    }

    private static double subst(double a, double b) {
        return a - b;
    }

    private static double div(double a, double b) {
        if (b == 0) {
            throw new CalculatorException();
        }
        return a / b;
    }

    private static double mult(double a, double b) {
        return a * b;
    }
}
