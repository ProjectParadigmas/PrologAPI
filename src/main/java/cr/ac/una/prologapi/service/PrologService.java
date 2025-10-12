package cr.ac.una.prologapi.service;

import org.jpl7.Query;
import org.jpl7.Term;
import org.jpl7.Variable;
import org.springframework.stereotype.Service;

@Service
public class PrologService {

    public int suma(int a, int b){
        String filePath = "consult('/opt/app/prolog/operaciones.pl')";
        System.out.println("Entra");
        Query consultQuery = new Query(filePath);
        System.out.println(filePath + " " + (consultQuery.hasSolution() ? "éxito" : "fallo"));

        // Crear variables para los argumentos del predicado
        Term x = new org.jpl7.Integer(a);
        Term y = new org.jpl7.Integer(b);
        Variable z = new Variable("Z");  // Variable de salida

        // Construir la consulta: suma(5, 3, Z)
        Query query = new Query("suma", new Term[]{x, y, z});

        // Ejecutar la consulta y obtener el resultado
        if (query.hasSolution()) {
            Term result = query.oneSolution().get("Z");
            System.out.println("Resultado de la suma: " + result);
            return result.intValue();
        } else {
            System.out.println("No se encontró solución.");
            return 0;
        }


    }
}
