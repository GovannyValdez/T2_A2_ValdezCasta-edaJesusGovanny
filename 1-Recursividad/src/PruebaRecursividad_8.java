/**
 * COMPLEJIDAD ALGORÍTMICA DEL METODO rotarNumero :
 * 
 * Este metodo realiza:
 * - contarDigitos(numero): O(d) donde d = número de dígitos
 * - Math.pow(10, exponente): O(1) (operación matemática básica)
 * - Llamada al método privado rotarNumero: O(r * d) donde r = rotaciones, d = dígitos
 * 
 * Complejidad total: O(r * d) donde r = rotaciones, d = número de dígitos
 */

/**
 * COMPLEJIDAD ALGORÍTMICA DEL METODO rotarNumero :
 * 
 * Análisis de la recursividad:
 * - Caso base: cuando rotaciones == 0 → O(1)
 * - Caso recursivo: se llama a sí mismo con rotaciones-1 hasta llegar a 0
 * - Número total de llamadas recursivas: r donde r = rotaciones
 * - En cada llamada: llama a rotarDigito que tiene complejidad O(d)
 * 
 * Ecuación de recurrencia: T(r) = T(r-1) + O(d)
 * Solución: O(r * d)
 * 
 * Complejidad total: O(r * d) donde r = rotaciones, d = número de dígitos
 */

/**
 * COMPLEJIDAD ALGORÍTMICA DEL METODO rotarDigito:
 * 
 * Operaciones:
 * - numero % 10: O(1)
 * - numero / 10: O(1) 
 * - dig * mult: O(1)
 * - aux + numero: O(1)
 * 
 * Todas las operaciones son constantes
 * 
 * Complejidad total: O(1)
 */

/**
 * COMPLEJIDAD ALGORÍTMICA DEL MÉTODO contarDigitos:
 * 
 * Análisis de la recursividad:
 * - Caso base: cuando numero < 10 = O(1)
 * - Caso recursivo: se llama a sí mismo con numero/10 hasta numero < 10
 * - Número total de llamadas recursivas: d donde d = número de dígitos
 * - En cada llamada: operaciones O(1) (división, suma)
 * 
 * Ecuación de recurrencia: T(n) = T(n/10) + O(1)
 * Solución: O(log10 n) = O(d) donde d = número de dígitos
 * 
 * Complejidad total: O(d) donde d = número de dígitos del número
 */
class Pruebas{
	
	public int rotarNumero(int numero, int rotaciones) {
		int exponente = contarDigitos(numero)-1;
		int mult = (int)Math.pow(10, exponente);
		
		return rotarNumero(numero, rotaciones, mult);
	}
	
	private int rotarNumero(int numero, int rotaciones, int mult) {
		if(rotaciones ==0) {
			return numero;
		}else {
			numero = rotarDigito(numero, mult);
			return rotarNumero(numero, rotaciones-1, mult);
		}
	}
	
	private int rotarDigito (int numero, int mult) {
		int dig = numero%10;
		numero = numero/10;
		int aux = dig*mult;
		numero = aux+numero;
		return numero;
	}
	
	private int contarDigitos(int numero) {
		int res;
		if(numero<10 ) {
			res = 1;
		}else {
			numero = numero/10;
			res = 1+ contarDigitos(numero);
		}
			return res;
	}
}

public class PruebaRecursividad_8 {

	

}