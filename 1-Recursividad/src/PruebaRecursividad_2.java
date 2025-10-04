
/**
 * COMPLEJIDAD ALGORITMICA DEL METODO calcularfactorial:
 * 
 * Análisis de la recursividad:
 * - Caso base: cuando numero == 0 o numero == 1 =O(1)
 * - Caso recursivo: se llama a sí mismo con numero-1 hasta llegar a 0 o 1
 * - Número total de llamadas recursivas: n donde n = numero
 * - En cada llamada: operación de multiplicación O(1)
 * 
 * 
 * Si estuviera correcto:
 * - Ecuación de recurrencia: T(n) = T(n-1) + O(1)
 * - Solución: O(n)
 * 
 * Complejidad teórica (si estuviera correcto): O(n)
 * Complejidad real: Recursión infinita para n=0 o n=1
 */

/**
 * COMPLEJIDAD ALGORITMICA DEL METODO calcularFactorial2:
 * 
 * Análisis de la recursividad:
 * - Caso base: cuando numero == 0 o numero == 1 = O(1)
 * - Caso recursivo: se llama a sí mismo con numero-1 hasta llegar al caso base
 * - Número total de llamadas recursivas: n donde n = numero
 * - En cada llamada: operación de multiplicación O(1)
 * 
 * Ecuación de recurrencia: T(n) = T(n-1) + O(1)
 * Solución: O(n)
 * 
 * Complejidad total: O(n)
 */
public class PruebaRecursividad_2 {

    public int calcularfactorial(int numero) {
        int res;
        
        if(numero == 0  || numero==1) {
            res =1;
        }else {
            
        }
        res = numero * calcularfactorial(numero-1);
        
        
        return res;
    }

    public int calcularFactorial2(int numero) {
        if(numero == 0 || numero ==1) {
            return 1;
        }else {
            return numero*calcularFactorial2(numero -1);
        }
        
    }
    
    public static void main(String[] args) {
       

    }

}

