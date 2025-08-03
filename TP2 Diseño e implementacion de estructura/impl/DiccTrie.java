package aed;

import java.util.ArrayList;

/* Invariante de representacion DiccTrie
     - 0 <= cardinal = cantidad de nodos definidos (estaDefinido == true) <= cantidad de nodos.

     - El diccTrie es un arbol.

     - Los nodos tienen exactamente un padre, exceptuando a la raiz que no tiene padres.

     - No se pueden llegar por dos claves distintas al mismo nodo.

     - Todos los claves son accesibles comenzando desde la raiz.
*/

public class DiccTrie<T> {

    private Nodo raiz;
    private int cardinal;

    /* Invariante de representacion Nodo
         - Un nodo tiene significado (estaDefinido == true) o alguno de sus descendientes esta definido (si el nodo no tiene siguientes entonces esta definido).

         - Siguientes es un arrayList de 256 de largo cuyos valores son null u otro nodo.

         - Si un nodo esta definido, entonces su variable palabra va a ser el String con el que se llega hasta al nodo.
    */

    private class Nodo {
        
        ArrayList<Nodo> siguientes;
        T valor;
        boolean estaDefinido;
        String palabra;

        Nodo() {                                    // Complejidad O (1)
            siguientes = new ArrayList<Nodo>();         // O (1)
            for (int i = 0; i < 256; i++) {             // O (1)
                siguientes.add(null);                       // O (1)
            }
            estaDefinido = false;                       // O (1)
        }

        public int numeroSiguientes() {             // Complejidad O (1)
            int res = 0;                                // O (1)
            for (int i = 0; i < 256; i++) {             // O (1)
                if (siguientes.get(i) != null) {            // O (1)
                    res += 1;                                   // O (1)
                }
            }
            return res;                                 // O (1)
        }
    }

    public DiccTrie() {             // Complejidad O (1)
        raiz = null;                    // O (1)
        cardinal = 0;                   // O (1)
    }

    public int cardinal() {         // Complejidad O (1)
	    return cardinal;                // O (1)
    }

    public void definir(String clave, T valor) {            // Complejidad O (|clave|)
        if (raiz == null) {                                     // O (1)
            raiz = new Nodo();                                      // O (1)
        }
        Nodo actual = raiz;                                     // O (1)
        for (int i = 0; i < clave.length(); i++) {              // O (|clave|)
            int ascii = (int) clave.charAt(i);                      // O (1)
            if (actual.siguientes.get(ascii) == null) {             // O (1)
                actual.siguientes.set(ascii, new Nodo());               // O (1)
            }
            actual = actual.siguientes.get(ascii);                  // O (1)
        }
        actual.valor = valor;                                   // O (1)
        actual.palabra = clave;                                 // O (1)
        if (actual.estaDefinido == false) {                     // O (1)
            actual.estaDefinido = true;                             // O (1)
            cardinal += 1;                                          // O (1)
        }
    }

    public boolean esta(String clave) {                     // Complejidad O (|clave|)
        if (raiz == null) {                                     // O (1)
            return false;                                           // O (1)
        }
        Nodo actual = raiz;                                     // O (1)
        for (int i = 0; i < clave.length(); i++) {              // O (|clave|)
            int ascii = (int) clave.charAt(i);                      // O (1)
            if (actual.siguientes.get(ascii) == null) {             // O (1)
                return false;                                           // O (1)
            }
            actual = actual.siguientes.get(ascii);                  // O (1)
        }
        if (actual.estaDefinido == true) {                      // O (1)
            return true;                                            // O (1)
        }
        return false;                                           // O (1)
    }

    public T obtener(String clave) {                                        // Complejidad O (|clave|)
        Nodo actual = raiz;                                                     // O (1)
        for (int i = 0; i < clave.length(); i++) {                              // O (|clave|)
            int ascii = (int) clave.charAt(i);                                      // O (1)
            actual = actual.siguientes.get(ascii);                                  // O (1)
        }
        return actual.valor;                                                    // O (1)
    }

    public void borrar(String clave) {                                      // Complejidad O (|clave|)
        Nodo actual = raiz;                                                     // O (1)
	    Nodo ultimo = raiz;                                                     // O (1)
	    int ultimoAscii = -1;                                                   // O (1)
        for (int i = 0; i < clave.length(); i++) {                              // O (|clave|)
            int ascii = (int) clave.charAt(i);                                      // O (1)
	        if (actual.estaDefinido == true || actual.numeroSiguientes() > 1) {     // O (1)
	        	ultimo = actual;                                                        // O (1)
		        ultimoAscii = ascii;                                                    // O (1)
	        }
            actual = actual.siguientes.get(ascii);                                  // O (1)
        }
        if (actual.numeroSiguientes() != 0) {                                   // O (1)
            actual.estaDefinido = false;                                            // O (1)
        } 
        else if (ultimoAscii == -1) {                                           // O (1)
            raiz = null;                                                            // O (1)
        } 
        else {                                                                  // O (1)
            ultimo.siguientes.set(ultimoAscii, null);                       // O (1)
        }
        cardinal -= 1;                                                          // O (1)
    }

    public String[] clavesOrdenadas() {         // Complejidad O (sumatoria (para cada String "clave" definida en el DiccTrie) (|clave|))
        String[] s = new String[cardinal];          // O (1)
        if (raiz == null) {                         // O (1)
            return s;                                   // O (1)
        }
        int[] indice = new int[1];                  // O (i)
        indice[0] = 0;                              // O (1)
        clavesOrdenadasRec(s, raiz, indice);        // O (cantidad de nodos no null sucesores de raiz) = O (cantidad total de nodos no null del DiccTrie) = O (sumatoria (para cada String "clave" definida en el DiccTrie) (|clave|))
        return s;                                   // O (1)
    }

    private void clavesOrdenadasRec(String[] s, Nodo n, int[] indice) {   // O (cantidad de nodos no null sucesores de n)
        for (int i = 0; i < 256; i++) {                                       // O (sumatoria (para cada Nodo "actual" != null en n.siguientes) (cantidad de nodos no null sucesores de actual))
            if (n.siguientes.get(i) != null) {                                    // O (cantidad de nodos no null sucesores de actual)
                Nodo actual = n.siguientes.get(i);                                    // O (1)
                if (actual.estaDefinido) {                                            // O (1)
                    s[indice[0]] = actual.palabra;                                        // O (1)
                    indice[0] += 1;                                                       // O (1)
                }
                clavesOrdenadasRec(s, actual, indice);                                // O (cantidad de nodos no null sucesores de actual)
            }
        }
    }
}