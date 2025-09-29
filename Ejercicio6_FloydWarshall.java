import java.util.*;

public class Ejercicio6_FloydWarshall {
    
    static final int INF = 99999; // Representa infinito
    
    public static void main(String[] args) {
        int V = 4;
        String[] nombres = {"A", "B", "C", "D"};
        
        // Crear matriz de adyacencia
        int[][] grafo = {
            {0, 5, INF, 10},
            {INF, 0, 3, INF},
            {INF, INF, 0, 1},
            {INF, INF, INF, 0}
        };
        
        System.out.println("=== ALGORITMO DE FLOYD-WARSHALL ===\n");
        System.out.println("Grafo dirigido:");
        System.out.println("(INF = no hay arista directa)\n");
        
        for(int i = 0; i < V; i++) {
            for(int j = 0; j < V; j++) {
                if(i != j && grafo[i][j] != INF) {
                    System.out.println("  " + nombres[i] + " → " + nombres[j] + 
                                     " (peso: " + grafo[i][j] + ")");
                }
            }
        }
        
        floydWarshallConCaminos(grafo, V, nombres);
    }
    
    static void floydWarshallConCaminos(int[][] grafo, int V, String[] nombres) {
        int[][] dist = new int[V][V];
        int[][] next = new int[V][V]; // Para reconstruir caminos
        
        // Inicializar matrices
        for(int i = 0; i < V; i++) {
            for(int j = 0; j < V; j++) {
                dist[i][j] = grafo[i][j];
                
                if(grafo[i][j] != INF && i != j) {
                    next[i][j] = j;
                } else {
                    next[i][j] = -1;
                }
            }
        }
        
        // Algoritmo de Floyd-Warshall
        for(int k = 0; k < V; k++) {
            for(int i = 0; i < V; i++) {
                for(int j = 0; j < V; j++) {
                    if(dist[i][k] != INF && dist[k][j] != INF &&
                       dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                        next[i][j] = next[i][k];
                    }
                }
            }
        }
        
        // Imprimir resultados
        System.out.println("\n=== MATRIZ DE DISTANCIAS MÍNIMAS ===\n");
        System.out.print("     ");
        for(int i = 0; i < V; i++) {
            System.out.printf("%5s", nombres[i]);
        }
        System.out.println();
        
        for(int i = 0; i < V; i++) {
            System.out.printf("%5s", nombres[i]);
            for(int j = 0; j < V; j++) {
                if(dist[i][j] == INF) {
                    System.out.printf("%5s", "INF");
                } else {
                    System.out.printf("%5d", dist[i][j]);
                }
            }
            System.out.println();
        }
        
        // Imprimir caminos reconstruidos
        System.out.println("\n=== CAMINOS RECONSTRUIDOS ===\n");
        
        for(int i = 0; i < V; i++) {
            for(int j = 0; j < V; j++) {
                if(i != j && dist[i][j] != INF) {
                    List<Integer> camino = reconstruirCamino(next, i, j);
                    
                    System.out.print("Distancia mínima " + nombres[i] + "→" + nombres[j] + 
                                   " = " + dist[i][j] + ", Camino: ");
                    
                    for(int k = 0; k < camino.size(); k++) {
                        System.out.print(nombres[camino.get(k)]);
                        if(k < camino.size() - 1) {
                            System.out.print(" → ");
                        }
                    }
                    System.out.println();
                }
            }
        }
        
        // Ejemplo específico como pide el ejercicio
        System.out.println("\n--- Ejemplo formato solicitado ---");
        int origen = 0; // A
        int destino = 3; // D
        
        if(dist[origen][destino] != INF) {
            List<Integer> camino = reconstruirCamino(next, origen, destino);
            System.out.print("Distancia mínima " + nombres[origen] + "→" + nombres[destino] + 
                           " = " + dist[origen][destino] + ", Camino: ");
            for(int k = 0; k < camino.size(); k++) {
                System.out.print(nombres[camino.get(k)]);
                if(k < camino.size() - 1) {
                    System.out.print(" → ");
                }
            }
            System.out.println();
        }
    }
    
    static List<Integer> reconstruirCamino(int[][] next, int origen, int destino) {
        List<Integer> camino = new ArrayList<>();
        
        if(next[origen][destino] == -1) {
            return camino; // No hay camino
        }
        
        camino.add(origen);
        int actual = origen;
        
        while(actual != destino) {
            actual = next[actual][destino];
            camino.add(actual);
        }
        
        return camino;
    }
}
