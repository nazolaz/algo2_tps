package aed;

import java.util.ArrayList;

/* Invariante de representacion
     - En la variable estudiantes, las claves son todos Strings de longitud acotada.

     - 0 <= valores de estudiantes <= cantidad de materias.

     - Para toda materia que se pueda acceder a traves de la variable carreras, la cantidad de alumnos de la materia es menor o igual
       a la cantidad de estudiantes del sistema. 

     - Cada clave en la variable alumnos de cada materia debe estar definida en la variable estudiantes

     - El cardinal de la variable carreras es mayor o igual al largo de cada ArrayList dentro de la variable nombres para cada materia.

     - El valor para dos claves de una misma materia en carreras distintas apuntan a la misma instancia de la clase materia.
*/

public class SistemaSIU {

    private DiccTrie<DiccTrie<Materia>> carreras;

    /* Diccionario cuyas claves son los nombres de las carreras y sus valores son diccionarios con los nombres de las materias de la carrera como clave
     * y la respectiva materia como valor.
     */

    private DiccTrie<Integer> estudiantes;

    /* Diccionario cuyas claves son las libretas universitarias de cada alumno y sus valores son la cantidad de materias a las que esta inscripto el alumno. */

    enum CargoDocente{
        AY2,
        AY1,
        JTP,
        PROF
    }

    /* La complejidad de SistemaSIU, por mas que esté escrita en otra forma, es igual a la esperada en la consigna.
     * La diferencia es que en el enunciado se separa la complejidad de recorrer los nombres de las carreras en otra sumatoria mientras que la nuestra lo hace todo en una sola.
     * Si se analiza la complejidad que escribimos junto al algoritmo, se ve que cada carrera se recorrerá una vez por cada materia que tenga,
     * lo cual se puede extraer como la primera sumatoria de la complejidad de la consigna y así quedarían iguales.
     */

    public SistemaSIU(InfoMateria[] infoMaterias, String[] libretasUniversitarias) {        // O (sumatoria (para cada InfoMateria "nombresMateria" en infoMaterias) (sumatoria (para cada ParCarreraMateria "nombreCarrera", "nombreMateria" en nombresMateria) (|nombreCarrera| + |nombreMateria|)) + |libretasUniversitarias|)
        carreras = new DiccTrie<DiccTrie<Materia>>();                                           // O (1)
        for (int i = 0; i < infoMaterias.length; i++) {                                         // O (sumatoria (para cada InfoMateria "nombresMateria" en infoMaterias) (sumatoria (para cada ParCarreraMateria "nombreCarrera", "nombreMateria" en nombresMateria) (|nombreCarrera| + |nombreMateria|)))
            InfoMateria nombresMateria = infoMaterias[i];                                           // O (1)
            Materia materia = new Materia();                                                        // O (1)
            for (int j = 0; j < nombresMateria.getParesCarreraMateria().length; j++) {              // O (sumatoria (para cada ParCarreraMateria "nombreCarrera", "nombreMateria" en nombresMateria) (|nombreCarrera| + |nombreMateria|))
                ParCarreraMateria parCarreraMateria = nombresMateria.getParesCarreraMateria()[j];       // O (1) 
                String nombreCarrera = parCarreraMateria.getCarrera();                                  // O (1)
                String nombreMateria = parCarreraMateria.getNombreMateria();                            // O (1)
                if (!carreras.esta(nombreCarrera)) {                                                    // O (|nombreCarrera| + |nombreMateria|)
                    DiccTrie<Materia> materiasCarrera = new DiccTrie<Materia>();                            // O (1)
                    materiasCarrera.definir(nombreMateria, materia);                                        // O (|nombreMateria|)
                    carreras.definir(nombreCarrera, materiasCarrera);                                       // O (|nombreCarrera|)
                    materia.agregarNombreMateria(nombreMateria, materiasCarrera);                           // O (|nombreMateria|)
                } else {                                                                                // O (|nombreCarrera| + |nombreMateria|)
                    DiccTrie<Materia> materiasCarrera = carreras.obtener(nombreCarrera);                    // O (|nombreCarrera|)
                    materiasCarrera.definir(nombreMateria, materia);                                        // O (|nombreMateria|)
                    materia.agregarNombreMateria(nombreMateria, materiasCarrera);                           // O (|nombreMateria|)
                }
            }
        }
        estudiantes = new DiccTrie<Integer>();                                                  // O (1)
        for (int i = 0; i < libretasUniversitarias.length; i++) {                               // O (|libretasUniversitarias|)                         
            String LU = libretasUniversitarias[i];                                                  // O (1)
            estudiantes.definir(LU, 0);                                                       // O (1)
        }
    }

    public void inscribir(String estudiante, String carrera, String materia) {          // Complejidad O (|carrera| + |materia|)
        DiccTrie<Materia> materiasCarrera = carreras.obtener(carrera);                      // O (|carrera|)
        Materia infoMateria = materiasCarrera.obtener(materia);                             // O (|materia|)
        Integer cantidadMaterias = estudiantes.obtener(estudiante);                         // O (1)
        infoMateria.inscribirEnMateria(estudiante);                                         // O (1)
        estudiantes.definir(estudiante, cantidadMaterias + 1);                              // O (1) 
    }

    public void agregarDocente(CargoDocente cargo, String carrera, String materia) {    // Complejidad O (|carrera| + |materia|)
        DiccTrie<Materia> materiasCarrera = carreras.obtener(carrera);                      // O (|carrera|)
        Materia infoMateria = materiasCarrera.obtener(materia);                             // O (|materia|)
        if (cargo == CargoDocente.PROF) {                                                   // O (1)
            infoMateria.agregarDocenteMateria(0);                                               // O (1)          
        } else if (cargo == CargoDocente.JTP) {                                             // O (1)
            infoMateria.agregarDocenteMateria(1);                                               // O (1)
        } else if (cargo == CargoDocente.AY1) {                                             // O (1)
            infoMateria.agregarDocenteMateria(2);                                               // O (1)
        } else {                                                                            // O (1)
            infoMateria.agregarDocenteMateria(3);                                               // O (1)
        }
    }

    public int[] plantelDocente(String materia, String carrera) {                       // Complejidad O (|carrera| + |materia|)
        DiccTrie<Materia> materiasCarrera = carreras.obtener(carrera);                      // O (|carrera|)
        Materia infoMateria = materiasCarrera.obtener(materia);                             // O (|materia|)
        ArrayList<Integer> plantelDocente = infoMateria.plantelDocenteMateria();            // O (1)
        int[] res = new int[4];                                                             // O (1)
        for (int i = 0; i < 4; i++) {                                                       // O (1)
            res[i] = plantelDocente.get(i);                                                     // O (1)
        }
        return res;	                                                                        // O (1)
    }

    public void cerrarMateria(String materia, String carrera) {                                 // Complejidad O (|carrera| + |materia| + sumatoria (para cada clave "nombreMateria", secuencia "carrerasConNombre" en nombresMateria) (|carrerasConNombre| * |nombreMateria|) + |alumnosMateria|)
        DiccTrie<Materia> materiasCarrera = carreras.obtener(carrera);                              // O (|carrera|)
        Materia infoMateria = materiasCarrera.obtener(materia);                                     // O (|materia|)
        String[] alumnosMateria = infoMateria.alumnosInscriptos();                                      // O (infoMateria.alumnos.cardinal)
        for (int i = 0; i < alumnosMateria.length; i++) {                                               // O (|alumnosMateria| = infoMateria.alumnos.cardinal)
            String LU = alumnosMateria[i];                                                                  // O (1)
            Integer cantidadMaterias = estudiantes.obtener(LU) - 1;                                     // O (1)
            estudiantes.definir(LU, cantidadMaterias);                                                  // O (1)
        }
        DiccTrie<ArrayList<DiccTrie<Materia>>> nombresMateria = infoMateria.nombresMateria();       // O (1)
        String[] nombres = nombresMateria.clavesOrdenadas();                                        // O (sumatoria (para cada clave "nombreMateria" en nombresMateria) (|nombreMateria|)) 
        for (int i = 0; i < nombres.length; i++) {                                                  // O (sumatoria (para cada clave "nombreMateria", secuencia "carrerasConNombre" en nombresMateria) (|carrerasConNombre| * |nombreMateria|))
            String nombreMateria = nombres[i];                                                          // O (1)
            ArrayList<DiccTrie<Materia>> carrerasConNombre = nombresMateria.obtener(nombreMateria);     // O (|nombreMateria|)
            for (int j = 0; j < carrerasConNombre.size(); j++) {                                        // O (|carrerasConNombre| * |nombreMateria|)
                DiccTrie<Materia> infoCarrera = carrerasConNombre.get(j);                                   // O (1)
                infoCarrera.borrar(nombreMateria);                                                          // O (|nombreMateria|)
            }
        }
    }

    public int inscriptos(String materia, String carrera) {               // Complejidad O (|carrera| + |materia|)
        DiccTrie<Materia> materiasCarrera = carreras.obtener(carrera);        // O (|carrera|)
        Materia infoMateria = materiasCarrera.obtener(materia);               // O (|materia|)
        return infoMateria.cantidadAlumnos();	                              // O (1)
    }

    public boolean excedeCupo(String materia, String carrera) {           // Complejidad O (|carrera| + |materia|)
        DiccTrie<Materia> materiasCarrera = carreras.obtener(carrera);        // O (|carrera|)
        Materia infoMateria = materiasCarrera.obtener(materia);               // O (|materia|)
        return infoMateria.materiaExcedeCupo();                               // O (1)
    }

    public String[] carreras() {                                          // Complejidad O (sumatoria (para cada clave "carrera" en carreras) (|carrera|))             
        return carreras.clavesOrdenadas();                                    // O (sumatoria (para cada clave "carrera" en carreras) (|carrera|))
    }

    public String[] materias(String carrera) {                            // Complejidad O (|carrera| + sumatoria (para cada clave "nombreMateria" en materiascarrera) (|nombreMateria|))
        DiccTrie<Materia> materiasCarrera = carreras.obtener(carrera);        // O (|carrera|)
        return materiasCarrera.clavesOrdenadas();                             // O (sumatoria (para cada clave "nombreMateria" en materiasCarrera) (|nombreMateria|))
    }

    public int materiasInscriptas(String estudiante) {                    // Complejidad O (1)
        return estudiantes.obtener(estudiante);                               // O (1) porque la clave es acotada
    }
}
