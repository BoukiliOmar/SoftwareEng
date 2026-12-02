import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import java.util.Collections;
public class PolynomialTest {
    @Test 
    void polyHas_two_Solutions(){
        Polynomial p = new Polynomial(2, -1, -1);
        List<Double> res = p.roots();
        Collections.sort(res);
        assertEquals(List.of(-0.5, 1.0), res);
    }

    @Test 
    void polyHas_one_solution(){
        Polynomial p = new Polynomial(1, 2, 1);
        List<Double> res = p.roots();
        assertEquals(List.of(-1.0), res);
    }
    @Test 
    void polyHas_no_solution(){
        Polynomial p = new Polynomial(1, 1, 1);
        List<Double> res = p.roots();
        assertTrue(res.isEmpty());
    }
}
