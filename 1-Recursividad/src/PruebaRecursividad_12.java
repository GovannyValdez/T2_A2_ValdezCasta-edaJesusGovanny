/**
 * COMPLEJIDAD ALGORITMICA DEL METODO invertirCadena:
 * 
 * Este metodo realiza:
 * - cad.length(): O(1) en Java (las strings guardan su longitud)
 * - Llamada a invertirCadena2: O(n) donde n = longitud de la cadena
 * 
 * Complejidad total: O(n)
 */

/**
 * COMPLEJIDAD ALGORITMICA DEL METODO invertirCadena :
 * 
 * ERROR: Este método tiene recursión infinita porque siempre se llama con el mismo 'pos'
 * - En cada llamada: pos no cambia, por lo que siempre es >= 0
 * - Esto causaría StackOverflowError
 * - Si funcionara correctamente, sería O(n) donde n = pos
 * 
 * Complejidad teórica (si estuviera correcto): O(n)
 * Complejidad real: Recursión infinita
 */

/**
 * COMPLEJIDAD ALGORITMICA DEL MÉTODO invertirCadena2:
 * 
 * Análisis de la recursividad:
 * - Caso base: cuando pos < 0 =O(1)
 * - Caso recursivo: se llama a sí mismo con pos-1 hasta llegar a -1
 * - Número total de llamadas recursivas: n + 1 donde n = pos inicial
 * - En cada llamada: charAt (O(1)) y concatenación de strings (O(k) donde k es la longitud del string resultante)
 * - La concatenación en cada nivel hace que la complejidad sea O(n²) en el peor caso
 * 
 * Ecuación de recurrencia: T(n) = T(n-1) + O(n)
 * Solución: O(n²)
 * 
 * Complejidad total: O(n²)
 */
class Cadena{
	
	public String invertirCadena(String cad) {
		
		int pos = cad.length()-1;
		return invertirCadena2(cad, pos);
	}
	
	private String invertirCadena(String cad, int pos) {
		
		
		String res;
		if(pos<0) {
			res = "";
		}else {
			char actual = cad.charAt(pos);
			res = actual+invertirCadena(cad, pos);
		}
		return res;
	}
	
	public String invertirCadena2(String cad, int pos) {
		
		
		
		if(pos<0) {
			return "";
		}else {
			char actual = cad.charAt(pos);
			return actual+invertirCadena2(cad,pos-1);
		}
	}
}

public class PruebaRecursividad_12 {

}