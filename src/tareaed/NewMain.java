package tareaed;

public class NewMain {

    public static void main(String[] args) {
        GrafoMatriz grafo = new GrafoMatriz(4);

        // Agregamos los vértices
        grafo.agregarVertice("A");
        grafo.agregarVertice("B");
        grafo.agregarVertice("C");
        grafo.agregarVertice("D");

        // Agregamos las aristas
        grafo.agregarArista("A", "B");
        grafo.agregarArista("B", "C");
        grafo.agregarArista("C", "D");
        grafo.agregarArista("D", "A");

        // Mostramos la matriz
        grafo.mostrarMatriz();
    }
}

