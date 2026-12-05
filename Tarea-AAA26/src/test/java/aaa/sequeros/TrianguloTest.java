package aaa.sequeros;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TrianguloTest {

    @Test
    public void testCalcularArea() {
        Triangulo t = new Triangulo(3, 4);
        assertEquals(6.0, t.calcularArea(), 0);
    }

    @Test
    public void testCalcularPerimetro() {
        Triangulo t = new Triangulo(3, 4);
        assertEquals(12.0, t.calcularPerimetro(), 0);
    }
}