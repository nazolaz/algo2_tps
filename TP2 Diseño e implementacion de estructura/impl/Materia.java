package aed;
import java.util.ArrayList;

/*Invariante de reprentacion Materia
     - En la variable alumnos, las claves son todos Strings de longitud acotada.

     - En la variable alumnos, los valores son iguales a sus respectivas claves.

     - La variable docentes es un ArrayList de longitud igual a 4.

     - Cada indice del ArrayList de la variable docentes es mayor o igual a 0.
     
     - En cada DiccTrie<Materia> que pertenece al ArrayList obtenido por una clave dentro de la variable nombres, debe estar definida esa misma 
       clave y su valor apunta a esta misma instancia de materia.
*/

public class Materia {

    private DiccTrie<String> alumnos;

    /* Diccionario que almacena las LU de los alumnos inscriptos a la materia. */

    private ArrayList<Integer> docentes;

    /* ArrayList de longitud 4 que por cada indice, almacena la cantidad de docentes de cierto cargo para la materia.  
     * Indice 0 representa profesores
     * indice 1 representa JTPs
     * indice 2 representa ayudantes de primera
     * indice 3 representa ayudantes de segunda
     */

    private DiccTrie<ArrayList<DiccTrie<Materia>>> nombres;

    /* Diccionario cuyas claves son los distintos nombres que tiene la materia y, para cada clave, su valor es un ArrayList que contiene un diccionario 
     * para todas las carreras a las cuales les corresponde ese nombre para la materia. Estos diccionarios tienen como clave los nombres de todas las materias 
     * de su respectiva carrera y como valores dichas materias.
     */

    public Materia(){                                               // Complejidad O (1)
        alumnos = new DiccTrie<String>();                               // O (1)             
        docentes = new ArrayList<Integer>();                            // O (1)
        nombres = new DiccTrie<ArrayList<DiccTrie<Materia>>>();         // O (1)                           
        for (int i = 0; i < 4; i++) {                                   // O (1)
            docentes.add(0);                                                // O (1)
        }
    }

    public String[] alumnosInscriptos() {                           // Complejidad O (alumnos.cardinal)
        return alumnos.clavesOrdenadas();                               // O (alumnos.cardinal)
    } 

    public void agregarNombreMateria(String nombre, DiccTrie<Materia> materiasCarrera){         // Complejidad O (|nombre|)
        if (nombres.esta(nombre)) {                                                                 // O (|nombre|)
            ArrayList<DiccTrie<Materia>> carrerasMateria = nombres.obtener(nombre);                     // O (|nombre|)
            carrerasMateria.add(materiasCarrera);                                                       // O (1)
        } else {                                                                                    // O (|nombre|)
            ArrayList<DiccTrie<Materia>> carrerasMateria = new ArrayList<DiccTrie<Materia>>();          // O (1)
            carrerasMateria.add(materiasCarrera);                                                       // O (1)
            nombres.definir(nombre, carrerasMateria);                                                   // O (|nombre|)
        }
    }

    public DiccTrie<ArrayList<DiccTrie<Materia>>> nombresMateria(){         // Complejidad O (1)
        return nombres;                                                         // O (1)
    }

    public void inscribirEnMateria(String LU){                              // Complejidad O (1)
        alumnos.definir(LU, LU);                                                // O (1) (clave acotada)
    }

    public Integer cantidadAlumnos(){                                       // Complejidad O (1)
        return alumnos.cardinal();                                              // O (1)                       
    }

    public void agregarDocenteMateria(int cargo){                           // Complejidad O (1)
        int docentesActuales = docentes.get(cargo);                             // O (1)
        docentes.set(cargo, docentesActuales + 1);                              // O (1)
    }

    public ArrayList<Integer> plantelDocenteMateria(){                      // Complejidad O (1)
        return docentes;                                                        // O (1)
    }

    public boolean materiaExcedeCupo(){                                     // Complejidad O (1)
        int cantAlumnos = alumnos.cardinal();                                   // O (1)
        boolean pocosProfes = cantAlumnos > docentes.get(0) * 250;              // O (1)
        boolean pocosJTPs = cantAlumnos > docentes.get(1) * 100;                // O (1)
        boolean pocosAY1 = cantAlumnos > docentes.get(2) * 20;                  // O (1)
        boolean pocosAY2 = cantAlumnos > docentes.get(3) * 30;                  // O (1)
        return pocosProfes || pocosJTPs || pocosAY1 || pocosAY2;                // O (1)
    }
}

