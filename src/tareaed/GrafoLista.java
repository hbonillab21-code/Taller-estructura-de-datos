package tareaed;
import java.util.*;
import java.util.HashMap;

public class GrafoLista {
    public Map<String, List<String>> listaAdyacencia;

    // Constructor
    public GrafoLista() {
        listaAdyacencia = new HashMap<>();
    }

    // Método para agregar un vértice
    public void agregarVertice(String vertice) {
        if (!listaAdyacencia.containsKey(vertice)) {
            listaAdyacencia.put(vertice, new ArrayList<>());
        } else {
            System.out.println("El vértice " + vertice + " ya existe.");
        }
    }

    // Método para agregar una arista (grafo no dirigido)
    public void agregarArista(String origen, String destino) {
        // Asegurar que ambos vértices existan
        agregarVertice(origen);
        agregarVertice(destino);

        // Añadir conexión en ambos sentidos
        listaAdyacencia.get(origen).add(destino);
        listaAdyacencia.get(destino).add(origen);
    }

    // Mostrar grafo
    public void mostrarGrafo() {
        for (String vertice : listaAdyacencia.keySet()) {
            System.out.println(vertice + " -> " + listaAdyacencia.get(vertice));
        }
    }

    // Método main para probar
    public static void main(String[] args) {
        GrafoLista grafo = new GrafoLista();

        // Probar con A-B, A-C, B-D
        grafo.agregarArista("A", "B");
        grafo.agregarArista("A", "C");
        grafo.agregarArista("B", "D");

      
    }
}

