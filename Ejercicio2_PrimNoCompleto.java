import java.util.*;

public class Ejercicio2_PrimNoCompleto {
    
    public static void main(String[] args) {
        // Crear un grafo no completo con algunos vértices aislados
        int V = 8;
        int[][] grafo = new int[V][V];
        
        // Componente conectado 1: vertices 0, 1, 2, 3
        grafo[0][1] = grafo[1][0] = 4;
        grafo[0][2] = grafo[2][0] = 3;
        grafo[1][2] = grafo[2][1] = 2;
        grafo[1][3] = grafo[3][1] = 5;
        grafo[2][3] = grafo[3][2] = 1;
        
        // Componente conectado 2: vertices 4, 5
        grafo[4][5] = grafo[5][4] = 7;
        
        // Vertices aislados: 6, 7
        
        System.out.println("=== ALGORITMO DE PRIM CON DETECCIÓN DE CONEXIÓN ===\n");
        System.out.println("Grafo con " + V + " vértices:");
        imprimirGrafo(grafo);
        
        // Intentar calcular MST con Prim
        primConDeteccion(grafo, V);
    }
    
    static void primConDeteccion(int[][] grafo, int V) {
        int[] parent = new int[V];  // Para almacenar el MST
        int[] key = new int[V];     // Para seleccionar arista de peso mínimo
        boolean[] mstSet = new boolean[V]; // Vértices incluidos en MST
        
        // Inicializar keys como infinito
        Arrays.fill(key, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        
        key[0] = 0; // Empezar desde el vértice 0
        
        List<String> aristasEnMST = new ArrayList<>();
        int costoTotal = 0;
        int verticesConectados = 0;
        
        for(int count = 0; count < V; count++) {
            // Encontrar el vértice con key mínimo
            int u = minKey(key, mstSet, V);
            
            if(u == -1) {
                // No hay más vértices alcanzables
                break;
            }
            
            mstSet[u] = true;
            verticesConectados++;
            
            // Agregar la arista al MST (excepto para el primer vértice)
            if(parent[u] != -1) {
                aristasEnMST.add(parent[u] + " - " + u + " (peso: " + key[u] + ")");
                costoTotal += key[u];
            }
            
            // Actualizar keys de los vértices adyacentes
            for(int v = 0; v < V; v++) {
                if(grafo[u][v] != 0 && !mstSet[v] && grafo[u][v] < key[v]) {
                    parent[v] = u;
                    key[v] = grafo[u][v];
                }
            }
        }
        
        // Verificar si el grafo es conexo
        System.out.println("\nResultado:");
        System.out.println("Vértices conectados: " + verticesConectados + " de " + V);
        
        if(verticesConectados < V) {
            System.out.println("\n❌ El grafo no tiene árbol de expansión mínima");
            System.out.println("Razón: El grafo NO es conexo");
            System.out.println("\nÁrbol parcial encontrado (componente conexo):");
            for(String arista : aristasEnMST) {
                System.out.println("  " + arista);
            }
            System.out.println("Costo del árbol parcial: " + costoTotal);
        } else {
            System.out.println("\n✓ El grafo ES conexo. MST encontrado:");
            for(String arista : aristasEnMST) {
                System.out.println("  " + arista);
            }
            System.out.println("\nCosto total del MST: " + costoTotal);
        }
    }
    
    static int minKey(int[] key, boolean[] mstSet, int V) {
        int min = Integer.MAX_VALUE;
        int minIndex = -1;
        
        for(int v = 0; v < V; v++) {
            if(!mstSet[v] && key[v] < min) {
                min = key[v];
                minIndex = v;
            }
        }
        
        return minIndex;
    }
    
    static void imprimirGrafo(int[][] grafo) {
        System.out.println("\nAristas del grafo:");
        for(int i = 0; i < grafo.length; i++) {
            for(int j = i + 1; j < grafo[i].length; j++) {
                if(grafo[i][j] != 0) {
                    System.out.println("  " + i + " - " + j + " (peso: " + grafo[i][j] + ")");
                }
            }
        }
    }
}
