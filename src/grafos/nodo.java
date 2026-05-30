package grafos;


public class nodo {
    int vertice;
    nodo siguiente;
    public nodo(int vertice, nodo siguiente) {
        this.vertice = vertice;
        this.siguiente = siguiente;
    }
    public int getVertice() {
        return vertice;
    }
    public void setVertice(int vertice) {
        this.vertice = vertice;
    }
    public nodo getSiguiente() {
        return siguiente;
    }
    public void setSiguiente(nodo siguiente) {
        this.siguiente = siguiente;
    }
    
  
}
