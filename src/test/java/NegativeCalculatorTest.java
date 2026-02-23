import model.Calculator;
import model.CalculatorException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class NegativeCalculatorTest {
    @DataProvider
    public Object[][] negativeData() {
        return new Object[][]{
                {"+", "a", "1"},
                {"-", "2.1", "c"},
                {"*", "a", "c"},
                {"/", "3", "0"},
                {"%", "4", "3"},
                {"", "2", "1"},
                {"+", " ", "1"},
                {"-", "2", ""},
                {"+", String.valueOf(Integer.MAX_VALUE) , "1.5"},
                {"-", String.valueOf(Integer.MIN_VALUE), "2"},
                {"+", String.valueOf((long) Integer.MAX_VALUE + 10) , "1.5"},
                {"-", String.valueOf((long) Integer.MIN_VALUE - 10), "2"}
        };
    }

    @Test(dataProvider = "negativeData", expectedExceptions = CalculatorException.class)
    public void negativeTest(String operator, String a, String b) {
        String[] params = {operator, a, b};
        Calculator.execute(params);
    }
}
