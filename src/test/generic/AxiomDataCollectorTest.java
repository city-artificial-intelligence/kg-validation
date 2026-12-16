package generic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AxiomDataCollectorTest {
    
    @Test
    void simpleAssertion(){
        int a = 2;
        int b = 2;
        assertEquals(4, a+b);
    }
}
