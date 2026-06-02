package Practica_algoritmo.app;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	int[] numeros = {1, 2, 3};
    	
    	//int[] numeros = {1, 2, 3};
    	//vacio = 0 elementos
    	//int[] numeros = new int[0];    	
    	
    	
    	
    	//boolean resultado = AnalizadorNumeros.esCreciente(null);
    	boolean resultado = AnalizadorNumeros.esCreciente(numeros);
        System.out.println("resultado = " + resultado);
    }
}
