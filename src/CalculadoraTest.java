package src;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class CalculadoraTest {

    private final Calculadora calculadora = new Calculadora();

    @Test
    void testSumar() {
        assertEquals(15.0, calculadora.sumar(10.0, 5.0));
    }

    @Test
    void testRestar() {
        assertEquals(5.0, calculadora.restar(10.0, 5.0));
    }

    @Test
    void testMultiplicar() {
        assertEquals(50.0, calculadora.multiplicar(10.0, 5.0));
    }

    @Test
    void testDividir() {
        assertEquals(2.0, calculadora.dividir(10.0, 5.0));
    }

    @Test
    void testDividirEntreCeroLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> calculadora.dividir(10.0, 0.0));
    }
}
