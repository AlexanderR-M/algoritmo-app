package Practica_algoritmo.app;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class AppTest {

    /**
     * Rigorous Test :-)
     */
    @Test
    public void shouldAnswerWithTrue() {
        int[] numeros = {1, 2, 3};
        assertTrue(AnalizadorNumeros.esCreciente(numeros));

        //int[] numeros = {1, 2, 3};
        //vacio = 0 elementos
        //int[] numeros = new int[0];



        //boolean resultado = AnalizadorNumeros.esCreciente(null);
        boolean resultado = AnalizadorNumeros.esCreciente(numeros);

    }
}
