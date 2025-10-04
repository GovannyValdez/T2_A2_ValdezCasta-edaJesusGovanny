/**
 * COMPLEJIDAD ALGORITMICA DEL METOD verificarCadena :
 * 
 * Este metodo realiza:
 * - toLowerCase(): O(n) donde n = longitud de la cadena
 * - Llamada al método privado verificarCadena: O(n²)
 * 
 * Complejidad total: O(n²) (domina la operación cuadrática)
 */

/**
 * COMPLEJIDAD ALGORITMICA DEL METODO verificarCadena :
 * 
 * Análisis de la recursividad:
 * - Caso base: cuando pos == cad.length() =O(1)
 * - Caso recursivo: se llama a sí mismo con pos+1 hasta llegar al final
 * - Número total de llamadas recursivas: n donde n = longitud de la cadena
 * 
 * Operaciones en cada llamada:
 * - cad.charAt(pos): O(1)
 * - aux.contains(actual + ""): O(m) donde m = longitud actual de aux
 * - aux = aux + actual: O(m) (crea nuevo string y copia todos los caracteres)
 * 
 * En el peor caso (cuando no hay caracteres repetidos):
 * - aux crece de 0 a n-1 caracteres
 * - Suma de complejidades: O(1 + 2 + 3 + ... + n) = O(n²)
 * 
 * Ecuación de recurrencia: T(n) = T(n-1) + O(n)
 * Solución: O(n²)
 * 
 * Complejidad total: O(n²)
 */

/**
 * COMPLEJIDAD ALGORITMICA DEL METODO verificarCadena2:
 * 
 * Misma lógica que verificarCadena:
 * - Mismo número de llamadas recursivas: O(n)
 * - Mismas operaciones O(m) en cada nivel
 * - Mismo crecimiento cuadrático
 * 
 * Complejidad total: O(n²)
 * 
 */
class CadenaVerificar{
	public boolean verificarCadena(String cad) {
		int pos = 0;
		String aux = "";
		return verificarCadena(cad.toLowerCase(), pos, aux);
	}

	private boolean verificarCadena(String cad, int pos, String aux) {
		boolean res;
		if (pos == cad.length()) {
			res = true;
		} else {
			char actual = cad.charAt(pos);
			if (aux.contains(actual + "")) {
				res = false;
			} else {
				aux = aux + actual;
				res = verificarCadena(cad, pos + 1, aux);
			}
		}
		return res;
	}

	private boolean verificarCadena2(String cad, int pos, String aux) {
		if (pos == cad.length()) {
			return true;
		} else {
			char actual = cad.charAt(pos);
			if (aux.contains(actual + "")) {
				return false;
			} else {
				aux = aux + actual;
				return verificarCadena2(cad, pos + 1, aux);
			}
		}
	}
}

public class PruebaRecursividad_14 {

}