import model.Calculator;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class PositiveCalculatorTest {
    @DataProvider
    public Object[][] positiveData() {
        return new Object[][]{
                {"+", "2", "2", 4.0},
                {"-", "10", "5", 5.0},
                {"*", "-3.2", "4", -12.8},
                {"/", "10", "2.0", 5.0},
                {"-", "1.5", "2.5", -1.0},
                {"+", String.valueOf(Integer.MAX_VALUE - 10), "10", (double) Integer.MAX_VALUE},
                {"-", String.valueOf(Integer.MIN_VALUE + 10), "10", (double) Integer.MIN_VALUE},
                {"-", String.valueOf(Integer.MAX_VALUE ), "10", (double) Integer.MAX_VALUE - 10},
                {"+", String.valueOf(Integer.MIN_VALUE ), "10", (double) Integer.MIN_VALUE + 10}
        };
    }

    @Test(dataProvider = "positiveData")
    public void positiveTest(String operator, String a, String b, double expected) {
        String[] params = {operator, a, b};
        String actual = Calculator.execute(params);
        Assert.assertEquals(Double.parseDouble(actual), expected, 0.001);
    }
}