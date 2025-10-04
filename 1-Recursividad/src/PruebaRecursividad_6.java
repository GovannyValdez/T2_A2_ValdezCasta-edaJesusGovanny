

/**
 * COMPLEJIDAD ALGORÍTMICA DEL MÉTODO invertirNumero :
 * 
 * Este metodo realiza:
 * - Inicialización de variable: O(1)
 * - Llamada al método privado invertirNumero: O(d) donde d = número de dígitos
 * 
 * Complejidad total: O(d) donde d = número de dígitos del número
 */

/**
 * COMPLEJIDAD ALGORÍTMICA DEL MÉTODO invertirNumero :
 * 
 * Análisis de la recursividad:
 * - Caso base: cuando numero == 0 → O(1)
 * - Caso recursivo: se llama a sí mismo con numero/10 hasta que numero == 0
 * - Número total de llamadas recursivas: d donde d = número de dígitos del número
 * - En cada llamada: operaciones O(1) (módulo, división, multiplicación, suma)
 * 
 * Ecuación de recurrencia: T(n) = T(n/10) + O(1)
 * Solución: O(log₁₀ n) = O(d) donde d = número de dígitos
 * 
 * Complejidad total: O(d) donde d = número de dígitos del número
 */

/**
 * COMPLEJIDAD ALGORÍTMICA DEL METODO invertirNumero2:
 * 
 * Misma lógica que el primer método invertirNumero:
 * - Mismo caso base: O(1)
 * - Misma recursión: procesa un dígito por llamada
 * - Mismo número de llamadas recursivas: d = número de dígitos
 * - Mismas operaciones O(1) por llamada
 * 
 * Complejidad total: O(d) donde d = número de dígitos del número
 */
public class PruebaRecursividad_6 {

	public int invertirNumero(int numero) {
		int res=0;
		return invertirNumero(numero,res);
	}
	
	private int invertirNumero(int numero, int res) {
		if(numero==0) {
			return res;
		}else {
			int residuo=numero%10;
			numero=numero/10;
			res=(res*10)+residuo;
			
			return invertirNumero(numero,res);
		}
	}
	
	private int invertirNumero2(int numero,int res) {
		int r;
		if(numero==0) {
			r=res;
			
			
		}else {
			int residuo =numero%10;
			numero =numero/10;
			res=(res*10)+residuo;
			r=invertirNumero2(numero,res);
		}
		
		return r;
	}
	
	
	
	

}
