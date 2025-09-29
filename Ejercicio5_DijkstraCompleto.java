import java.util.*;

public class Ejercicio5_DijkstraCompleto {
    
    public static void main(String[] args) {
        // Crear grafo de ejemplo con nombres de vértices
        int V = 5;
        String[] nombres = {"A", "B", "C", "D", "E"};
        
        int[][] grafo = new int[V][V];
        
        // Definir el grafo
        grafo[0][1] = 4;  // A-B
        grafo[0][2] = 2;  // A-C
        grafo[1][2] = 1;  // B-C
        grafo[1][3] = 5;  // B-D
        grafo[2][3] = 8;  // C-D
        grafo[2][4] = 10; // C-E
        grafo[3][4] = 2;  // D-E
        
        // Hacer el grafo no dirigido (simétrico)
        for(int i = 0; i < V; i++) {
            for(int j = 0; j < V; j++) {
                if(grafo[i][j] != 0) {
                    grafo[j][i] = grafo[i][j];
                }
            }
        }
        
        System.out.println("=== ALGORITMO DE DIJKSTRA CON CAMINOS ===\n");
        System.out.println("Grafo:");
        for(int i = 0; i < V; i++) {
            for(int j = i + 1; j < V; j++) {
                if(grafo[i][j] != 0) {
                    System.out.println("  " + nombres[i] + " - " + nombres[j] + 
                                     " (peso: " + grafo[i][j] + ")");
                }
            }
        }
        
        // Ejecutar Dijkstra desde el vértice A (índice 0)
        int origen = 0;
        System.out.println("\nCalculando caminos más cortos desde " + nombres[origen] + "...\n");
        
        dijkstraConCaminos(grafo, V, origen, nombres);
    }
    
    static void dijkstraConCaminos(int[][] grafo, int V, int origen, String[] nombres) {
        int[] dist = new int[V];
        int[] parent = new int[V];
        boolean[] visitado = new boolean[V];
        
        // Inicializar distancias como infinito y parent como -1
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        
        dist[origen] = 0;
        
        // Encontrar camino más corto para todos los vértices
        for(int count = 0; count < V; count++) {
            int u = minDistancia(dist, visitado, V);
            
            if(u == -1) break; // No hay más vértices alcanzables
            
            visitado[u] = true;
            
            // Actualizar distancias de los vecinos
            for(int v = 0; v < V; v++) {
                if(!visitado[v] && grafo[u][v] != 0 && 
                   dist[u] != Integer.MAX_VALUE &&
                   dist[u] + grafo[u][v] < dist[v]) {
                    dist[v] = dist[u] + grafo[u][v];
                    parent[v] = u;
                }
            }
        }
        
        // Imprimir resultados
        System.out.println("=== RESULTADOS ===\n");
        System.out.println("Distancias y caminos desde " + nombres[origen] + ":\n");
        
        for(int i = 0; i < V; i++) {
            if(i == origen) continue;
            
            if(dist[i] == Integer.MAX_VALUE) {
                System.out.println(nombres[origen] + " → " + nombres[i] + ": No hay camino");
            } else {
                // Reconstruir el camino usando el arreglo parent[]
                List<Integer> camino = new ArrayList<>();
                int actual = i;
                
                while(actual != -1) {
                    camino.add(0, actual);
                    actual = parent[actual];
                }
                
                // Imprimir camino con formato bonito
                System.out.print(nombres[origen] + " → " + nombres[i] + ": ");
                for(int j = 0; j < camino.size(); j++) {
                    System.out.print(nombres[camino.get(j)]);
                    if(j < camino.size() - 1) {
                        System.out.print(" → ");
                    }
                }
                System.out.println(" (costo " + dist[i] + ")");
            }
        }
        
        // Ejemplo de salida específica como pide el ejercicio
        System.out.println("\n--- Ejemplo de formato solicitado ---");
        // Buscar el camino de origen a D (índice 3)
        int destino = 3;
        if(dist[destino] != Integer.MAX_VALUE) {
            List<Integer> camino = new ArrayList<>();
            int actual = destino;
            
            while(actual != -1) {
                camino.add(0, actual);
                actual = parent[actual];
            }
            
            for(int j = 0; j < camino.size(); j++) {
                System.out.print(nombres[camino.get(j)]);
                if(j < camino.size() - 1) {
                    System.out.print(" → ");
                }
            }
            System.out.println(" (costo " + dist[destino] + ")");
        }
    }
    
    static int minDistancia(int[] dist, boolean[] visitado, int V) {
        int min = Integer.MAX_VALUE;
        int minIndex = -1;
        
        for(int v = 0; v < V; v++) {
            if(!visitado[v] && dist[v] < min) {
                min = dist[v];
                minIndex = v;
            }
        }
        
        return minIndex;
    }
}
