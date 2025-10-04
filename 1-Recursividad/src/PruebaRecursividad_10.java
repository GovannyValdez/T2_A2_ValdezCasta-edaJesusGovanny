
/**
 * COMPLEJIDAD ALGORITMICA DEL MÉTODO verificarDivisoresPropios:
 * 
 * Este metodo llama a sumarDivisoresPropios() que tiene complejidad O(n),
 * donde n = numero. Todas las demás operaciones son constantes O(1).
 * 
 * Complejidad total: O(n)
 */

/**
 * COMPLEJIDAD ALGORITMICA DEL MÉTODO sumarDivisoresPropios:
 * 
 * Análisis de la recursividad:
 * - Caso base: cuando div > (numero/2) → O(1)
 * - Caso recursivo: se llama a sí mismo con div+1 hasta llegar a numero/2
 * - Número total de llamadas recursivas: n/2 donde n = numero
 * - En cada llamada se realizan operaciones O(1) (módulo, suma, comparación)
 * 
 * Ecuación de recurrencia: T(n) = T(n-1) + O(1)
 * Solución: O(n) donde n = numero
 * 
 * Complejidad total: O(n)
 */
public class PruebaRecursividad_10 {

	public String verificarDivisoresPropios(int numero) {
		
		
		
		int div =1;
		int sumatoria = sumarDivisoresPropios(numero,div);
		
		String res="";
		if(sumatoria==numero) {
			
			res="Es un numero detectivo";
		}else {
			if(sumatoria< numero) {
				
				res = "Es numero defectivo";
				
			}else {
				
				res ="Es numero abundandte";
			}
		}
		
		return res;
		
	}
	
	private int sumarDivisoresPropios(int numero, int div){
			
		
		int res=0;
				if(div>(numero/2)) {
					res=0;
				}else {
					int aux=0;
					if(numero % div ==0) {
					aux=div;
						
					//res = div + sumarDivisoresPropios(numero, div+1);
					}else {
						res = aux + sumarDivisoresPropios(numero, div+1);
					}
					
				}
			return res;
			}
	
	
	public static void main(String[] args) {
		

	}

}