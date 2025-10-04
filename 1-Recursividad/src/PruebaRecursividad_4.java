/**
 * COMPLEJIDAD ALGORTÍMICA DEL MEODO dividir:
 * 
 * Análisis de la recursividad:
 * - Caso base 1: cuando divisor == 0 =O(1)
 * - Caso base 2: cuando dividendo < divisor = O(1)
 * - Caso recursivo: se llama a sí mismo con (dividendo - divisor, divisor)
 * - Número total de llamadas recursivas: n donde n = dividendo/divisor
 * - En cada llamada: operaciones O(1) (resta, comparación, suma)
 * 
 * El número de llamadas recursivas es igual al cociente de la división.
 * En el peor caso: cuando divisor = 1, se realizan n llamadas donde n = dividendo
 * 
 * Ecuación de recurrencia: T(n) = T(n-1) + O(1) donde n = dividendo/divisor
 * Solución: O(n)
 * 
 * Complejidad total: O(n) donde n = dividendo/divisor
 */

/**
 * COMPLEJIDAD ALGORÍTMICA DEL METODO dividir2:
 * 
 * Misma lógica que el método dividir:
 * - Mismos casos base: O(1)
 * - Misma recursión: resta el divisor en cada llamada
 * - Mismo número de llamadas recursivas: n = dividendo/divisor
 * - Mismas operaciones O(1) por llamada
 * 
 * 
 * Complejidad total: O(n) donde n = dividendo/divisor
 */
class Dividir{
	public int dividir(int dividendo, int divisor){
		int res;
		if (divisor ==0) {
			res = -1;
		}else {
		if(dividendo < divisor) {
			res =0;
		}else {
			dividendo = dividendo - divisor;
			res = 1+ dividir (dividendo, divisor);
		}
	}
		return res;
  }
	
	public int dividir2(int dividendo, int divisor){
		if (divisor ==0) {
			return -1;
		}else {
		if(dividendo < divisor) {
			return 0;
		}else {
			dividendo = dividendo - divisor;
			return 1+ dividir (dividendo, divisor); 
		}
	}
  }
	
}	



public class PruebaRecursividad_4 {

}