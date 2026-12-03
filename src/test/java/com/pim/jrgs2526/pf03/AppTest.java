package com.pim.jrgs2526.pf03;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Unit test for simple App.
 */
public class AppTest {

     @ParameterizedTest
    @CsvSource({
            "6, 1",
            "2, -1"
    })
    public void testCalcularAprobado(int nota, int esperado) {
        App main = new App();
        int resultado = main.calcularNota(nota);
        Assertions.assertEquals(esperado, resultado);
    }

    @Test
    public void testCalcularError() {
        App main = new App();
        try {
            int resultado = main.calcularNota(63);
        }
        catch (IllegalArgumentException e) {
            Assertions.assertEquals("Error al calcular la nota", e.getMessage());
            return;
        }
        Assertions.fail();
    }
}
