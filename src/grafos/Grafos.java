package grafos;
import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.List;

public class Grafos {
    public static void main(String[] args) {
        // 1. Pedir vértices: se espera algo como "1,2,3,4,5"
        String verticesLine = JOptionPane.showInputDialog(null, "Ingrese los verices separados por comas asi:'1,2,3,4,5' ");
        String[] vertStr = verticesLine.split(",");
        int[] vertices = new int[vertStr.length];
        for (int i = 0; i < vertStr.length; i++) {
            vertices[i] = Integer.parseInt(vertStr[i].trim());
        }
        
        // 2. Pedir aristas: se espera algo como "(1,2),(2,3),(3,4),(4,5)"
        String aristasLine = JOptionPane.showInputDialog("Ingresa las aristas en formato (a,b),(c,d),... ");
        // Limpiar: eliminar paréntesis y separar por ","
        String clean = aristasLine.replace("(", "").replace(")", "");
        String[] pares = clean.split(",");
        List<int[]> aristas = new ArrayList<>();
        for (int i = 0; i < pares.length; i += 2) {
            int u = Integer.parseInt(pares[i].trim());
            int v = Integer.parseInt(pares[i+1].trim());
            aristas.add(new int[]{u, v});
        }
        // Crear el grafo
        grafo g = new grafo(vertices, null, vertices.length);
        g.construirgrafo(vertices, aristas.toArray(new int[0][]));
        
        int opc=-1;
        do{
        try{
                String menu = "--MENU GRAFOS---\n\n"
                +"1. Mostrar Grafo\n"
                +"0. Salir";

                String entrada = JOptionPane.showInputDialog(null, menu, " Practica Grafos", JOptionPane.QUESTION_MESSAGE);
                if (entrada == null) {
                    opc= 0;
                    break;
                }
                opc= Integer.parseInt(entrada);
                switch (opc) {
                    case 1:
                        g.mostrarGrafo();
                        break;
                
                    default:
                        break;
                }
                
            }catch (Exception e) {
                // TODO: handle exception
            }

                
            
        }while (opc !=0);
            
        

    }
    
    
}
