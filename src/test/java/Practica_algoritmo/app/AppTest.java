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
    public void analizadorNumerosTest() {
        //1. mandar numeros crecientes 
    	//resultado esperado = true
    	int[] numeros = {10, 23, 38};
        assertTrue(AnalizadorNumeros.esCreciente(numeros));

        //2. mandar un array nulo
        assertTrue(!AnalizadorNumeros.esCreciente(null));
        //resultado esperado es false
        
        //3. mandar un array vacio
        //vacio = 0 elementos
        int[] vacio = new int[0];
        assertTrue(AnalizadorNumeros.esCreciente(vacio));
        //resultado esperado es true 
        
        //4. mandar un array con un solo elemento
        int[] unElemento = {259};
        assertTrue(AnalizadorNumeros.esCreciente(unElemento));
        //resultado esperado es true 

        
        //5. mandar un array con numeros que NO son crecientes
        int[] noCrecientes = {10, 5, 38};
        assertTrue(!AnalizadorNumeros.esCreciente(noCrecientes));
        
        
      

    }
}
