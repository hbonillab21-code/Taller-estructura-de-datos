package tareaed;

import java.util.ArrayList;

public class GrafoMatriz {
   public ArrayList<String> vertices;
    public int[][] matriz;

    public GrafoMatriz(int tamaño) {
        vertices = new ArrayList<>();
        matriz = new int[tamaño][tamaño];
    }

    // Agregar vértice
    public void agregarVertice(String vertice) {
        if (!vertices.contains(vertice)) {
            vertices.add(vertice);
        }
    }

    // Agregar arista
    public void agregarArista(String v1, String v2) {
        int i = vertices.indexOf(v1);
        int j = vertices.indexOf(v2);

        if (i != -1 && j != -1) {
            matriz[i][j] = 1;
            matriz[j][i] = 1; // grafo no dirigido
        }
    }

    // Mostrar matriz de adyacencia
    public void mostrarMatriz() {
        System.out.print("   ");
        for (String v : vertices) {
            System.out.print(v + " ");
        }
        System.out.println();

        for (int i = 0; i < vertices.size(); i++) {
            System.out.print(vertices.get(i) + "  ");
            for (int j = 0; j < vertices.size(); j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}
    
            
