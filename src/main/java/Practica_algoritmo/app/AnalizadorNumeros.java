/**
 * 
 */
package Practica_algoritmo.app;

/**
 * Devolver true si todos los elementos están ordenados de menor a mayor.
 Devolver true si el array tiene un único elemento.
 Devolver true si el array está vacío.
 Devolver false si encuentra algún elemento menor que el anterior.
 Finalizar la ejecución tan pronto como detecte que la secuencia deja de ser creciente.
 */
public class AnalizadorNumeros {

	public static boolean esCreciente(int[] numeros) {
		
		//control si array es nulo 
		if(numeros == null) {
			return false;
		}
		
		//control si array es vacio o tiene solo un elemento
		if(numeros.length == 0 || numeros.length == 1) {
			return true;
		}
		
		//empezamos desde el segundo elemento que es i = 1
		//miramos si el elemento actual es menor o igual que el elemento anterior (i - 1)
		
		for (int i = 1; i < numeros.length; i++) {
			if (numeros[i] <= numeros[i - 1]) {
				return false;
			}
		}
		
		//si llegamos a este punto son crecientes
		return true;
		
	}
}
