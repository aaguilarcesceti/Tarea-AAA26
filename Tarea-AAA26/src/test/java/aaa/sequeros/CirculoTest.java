package aaa.sequeros;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CirculoTest {

    @Test
    public void testCalcularArea() {
        Circulo c = new Circulo(5);
        assertEquals(25 * Math.PI, c.calcularArea(), 0.001);
    }

    @Test
    public void testCalcularPerimetro() {
        Circulo c = new Circulo(5);
        assertEquals(10 * Math.PI, c.calcularPerimetro(), 0.001);
    }
}