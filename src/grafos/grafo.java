package grafos;

public class grafo {
    private int[] vertices;
    private int[][] martizAdyacencia;
    private int n;


    public grafo(int[] vertices, int[][] martizAdyacencia, int n) {
        this.vertices = vertices;
        this.martizAdyacencia = martizAdyacencia;
        this.n = n;
    }
    public int[] getVertices() {
        return vertices;
    }
    public void setVertices(int[] vertices) {
        this.vertices = vertices;
    }
    public int[][] getMartizAdyacencia() {
        return martizAdyacencia;
    }
    public void setMartizAdyacencia(int[][] martizAdyacencia) {
        this.martizAdyacencia = martizAdyacencia;
    }
    public int getN() {
        return n;
    }
    public void setN(int n) {
        this.n = n;
    }
    
    // Metodos
    
public void construirgrafo(int[] vertices, int[][] aristas) {
    this.vertices = vertices;
    this.n = vertices.length;
    this.martizAdyacencia = new int[n][n];
    
    for (int i = 0; i < aristas.length; i++) {
        int u = aristas[i][0];
        int v = aristas[i][1];
        // Encontrar los índices de u y v en el arreglo de vértices
        int indexU = -1, indexV = -1;
        for (int j = 0; j < n; j++) {
            if (vertices[j] == u) indexU = j;
            if (vertices[j] == v) indexV = j;
        }
        if (indexU != -1 && indexV != -1) {
            martizAdyacencia[indexU][indexV] = 1; // Grafo dirigido
            // Para grafo no dirigido, también marcar la otra dirección:
            // martizAdyacencia[indexV][indexU] = 1;
        }
        }
    }

    public void mostrarGrafo() {
        System.out.println("Matriz de Adyacencia:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(martizAdyacencia[i][j] + " ");
            }
            System.out.println();
        }
    }
}


