import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    @Test
    void add_twoPositiveNumbers_shouldReturnSum() {
        // Arrange
        Calculator calc = new Calculator();
        // Act
        int result = calc.add(2, 3);
        // Assert
        assertEquals(5, result, "2 + 3 should equal 5");
    }

    @Test 
    void sub_twoPositiveNumbers_shouldReturnSub(){
        // Arrange
        Calculator calc = new Calculator();
        // Act
        int result = calc.sub(3,2);
        // Assert
        assertEquals(1, result, "3 - 1 should equal 1");
    }

    @Test 
    void mult_twopositiveNumbers_ShoultReturnMul(){
        // Arrange
        Calculator calc = new Calculator();
        // Act
        int result = calc.multiply(3,2);
        // Assert
        assertEquals(6, result, "3x2 should equal 6");
    }
    @Test
    void div_twoPositiveNumbers_shouldReturnDiv(){
        // Arrange
        Calculator calc = new Calculator();
        // Act
        double result = calc.divide(3,2);
        // Assert
        assertEquals(1.5, result, "3/2 should equal 1.5");
    }
    @Test
    void div_byZero_shoudReturn(){
        // Arrange
        Calculator calc = new Calculator();
        // Act
        // Assert
        assertThrows(ArithmeticException.class, () -> calc.divide(3, 0));
    }

}