import java.util.*;

public class Ejercicio4_CaminoCorto {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Crear grafo de ejemplo
        int V = 6;
        int[][] grafo = new int[V][V];
        
        // Inicializar grafo (0 significa no hay arista)
        grafo[0][1] = 7;
        grafo[0][2] = 9;
        grafo[0][5] = 14;
        grafo[1][2] = 10;
        grafo[1][3] = 15;
        grafo[2][3] = 11;
        grafo[2][5] = 2;
        grafo[3][4] = 6;
        grafo[4][5] = 9;
        
        // Hacer el grafo no dirigido
        for(int i = 0; i < V; i++) {
            for(int j = 0; j < V; j++) {
                if(grafo[i][j] != 0) {
                    grafo[j][i] = grafo[i][j];
                }
            }
        }
        
        System.out.println("=== ALGORITMO DE CAMINO MÁS CORTO ===\n");
        System.out.println("Grafo con " + V + " vértices (0 a " + (V-1) + ")\n");
        
        System.out.println("Aristas del grafo:");
        for(int i = 0; i < V; i++) {
            for(int j = i + 1; j < V; j++) {
                if(grafo[i][j] != 0) {
                    System.out.println("  " + i + " - " + j + " (peso: " + grafo[i][j] + ")");
                }
            }
        }
        
        // Pedir origen y destino
        System.out.print("\nIngrese el vértice de origen (0-" + (V-1) + "): ");
        int origen = scanner.nextInt();
        
        System.out.print("Ingrese el vértice de destino (0-" + (V-1) + "): ");
        int destino = scanner.nextInt();
        
        // Validar entrada
        if(origen < 0 || origen >= V || destino < 0 || destino >= V) {
            System.out.println("\nError: Vértices inválidos");
            scanner.close();
            return;
        }
        
        if(origen == destino) {
            System.out.println("\nOrigen y destino son el mismo vértice. Distancia = 0");
            scanner.close();
            return;
        }
        
        // Calcular camino más corto usando Dijkstra
        encontrarCaminoCorto(grafo, V, origen, destino);
        
        scanner.close();
    }
    
    static void encontrarCaminoCorto(int[][] grafo, int V, int origen, int destino) {
        int[] dist = new int[V];
        int[] parent = new int[V];
        boolean[] visitado = new boolean[V];
        
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        
        dist[origen] = 0;
        
        // Algoritmo de Dijkstra
        for(int count = 0; count < V - 1; count++) {
            int u = minDistancia(dist, visitado, V);
            
            if(u == -1) break;
            
            visitado[u] = true;
            
            for(int v = 0; v < V; v++) {
                if(!visitado[v] && grafo[u][v] != 0 && 
                   dist[u] != Integer.MAX_VALUE &&
                   dist[u] + grafo[u][v] < dist[v]) {
                    dist[v] = dist[u] + grafo[u][v];
                    parent[v] = u;
                }
            }
        }
        
        // Mostrar resultado
        System.out.println("\n=== RESULTADO ===\n");
        
        if(dist[destino] == Integer.MAX_VALUE) {
            System.out.println("No hay ruta posible entre los vértices");
        } else {
            System.out.println("Distancia más corta de " + origen + " a " + destino + ": " + dist[destino]);
            
            // Reconstruir camino
            List<Integer> camino = new ArrayList<>();
            int actual = destino;
            
            while(actual != -1) {
                camino.add(0, actual);
                actual = parent[actual];
            }
            
            System.out.print("Camino: ");
            for(int i = 0; i < camino.size(); i++) {
                System.out.print(camino.get(i));
                if(i < camino.size() - 1) {
                    System.out.print(" → ");
                }
            }
            System.out.println();
        }
    }
    
    static int minDistancia(int[] dist, boolean[] visitado, int V) {
        int min = Integer.MAX_VALUE;
        int minIndex = -1;
        
        for(int v = 0; v < V; v++) {
            if(!visitado[v] && dist[v] <= min) {
                min = dist[v];
                minIndex = v;
            }
        }
        
        return minIndex;
    }
}
