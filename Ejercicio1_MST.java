
import java.util.*;

public class Ejercicio1_MST {
    
    static class Arista implements Comparable<Arista> {
        int origen, destino, peso;
        
        Arista(int o, int d, int p) {
            origen = o;
            destino = d;
            peso = p;
        }
        
        @Override
        public int compareTo(Arista otra) {
            return this.peso - otra.peso;
        }
    }
    
    public static void main(String[] args) {
        int vertices = 10;
        int numAristas = 15;
        
        System.out.println("=== EJERCICIO 1: ALGORITMOS DE COSTOS MÍNIMOS ===\n");
        System.out.println("Generando grafo aleatorio con:");
        System.out.println("- " + vertices + " vértices");
        System.out.println("- " + numAristas + " aristas\n");
        
        // Generar grafo aleatorio
        Random rand = new Random();
        List<Arista> listaAristas = new ArrayList<>();
        int[][] matrizAdyacencia = new int[vertices][vertices];
        
        // Generar aristas aleatorias únicas
        Set<String> aristasGeneradas = new HashSet<>();
        int count = 0;
        
        while(count < numAristas) {
            int u = rand.nextInt(vertices);
            int v = rand.nextInt(vertices);
            
            // Evitar loops y aristas duplicadas
            if(u == v) continue;
            
            String arista = Math.min(u, v) + "-" + Math.max(u, v);
            if(aristasGeneradas.contains(arista)) continue;
            
            int peso = rand.nextInt(50) + 1; // Pesos entre 1 y 50
            
            listaAristas.add(new Arista(u, v, peso));
            matrizAdyacencia[u][v] = peso;
            matrizAdyacencia[v][u] = peso; // Grafo no dirigido
            
            aristasGeneradas.add(arista);
            count++;
        }
        
        // Mostrar las aristas generadas
        System.out.println("Aristas generadas:");
        for(int i = 0; i < listaAristas.size(); i++) {
            Arista a = listaAristas.get(i);
            System.out.printf("%2d. Vértice %d - Vértice %d (peso: %2d)\n", 
                            (i+1), a.origen, a.destino, a.peso);
        }
        
        // Construir y mostrar matriz de adyacencia
        System.out.println("\n--- MATRIZ DE ADYACENCIA AUTOMÁTICA ---\n");
        imprimirMatrizAdyacencia(matrizAdyacencia, vertices);
        
        // Calcular MST con Prim
        System.out.println("\n--- ALGORITMO DE PRIM ---");
        int costoPrim = algoritmoPrim(matrizAdyacencia, vertices);
        System.out.println("\nCosto del MST con Prim: " + costoPrim);
        
        // Calcular MST con Kruskal
        System.out.println("\n--- ALGORITMO DE KRUSKAL ---");
        int costoKruskal = algoritmoKruskal(listaAristas, vertices);
        System.out.println("\nCosto del MST con Kruskal: " + costoKruskal);
        
        // Comparar resultados
        System.out.println("\n=== COMPARACIÓN DE RESULTADOS ===");
        System.out.println("Costo MST (Prim):    " + costoPrim);
        System.out.println("Costo MST (Kruskal): " + costoKruskal);
        
        if(costoPrim == costoKruskal) {
            System.out.println("\n✓ ¡Los costos COINCIDEN! Ambos algoritmos son correctos.");
        } else {
            System.out.println("\n✗ ERROR: Los costos NO coinciden.");
        }
    }
    
    // Implementación del algoritmo de Prim
    static int algoritmoPrim(int[][] grafo, int V) {
        int[] key = new int[V];
        int[] parent = new int[V];
        boolean[] enMST = new boolean[V];
        
        // Inicializar todas las claves como infinito
        Arrays.fill(key, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        
        // Empezar desde el vértice 0
        key[0] = 0;
        
        int costoTotal = 0;
        List<String> aristasSeleccionadas = new ArrayList<>();
        
        for(int i = 0; i < V; i++) {
            // Encontrar el vértice con la clave mínima que no esté en el MST
            int u = buscarMinimo(key, enMST, V);
            
            if(u == -1) break; // Grafo desconectado
            
            enMST[u] = true;
            
            // Agregar arista al MST (excepto la primera)
            if(parent[u] != -1) {
                costoTotal += key[u];
                aristasSeleccionadas.add(parent[u] + " - " + u + " (peso: " + key[u] + ")");
            }
            
            // Actualizar las claves de los vértices adyacentes
            for(int v = 0; v < V; v++) {
                if(grafo[u][v] != 0 && !enMST[v] && grafo[u][v] < key[v]) {
                    parent[v] = u;
                    key[v] = grafo[u][v];
                }
            }
        }
        
        // Mostrar aristas seleccionadas
        System.out.println("\nAristas seleccionadas por Prim:");
        for(String arista : aristasSeleccionadas) {
            System.out.println("  " + arista);
        }
        
        return costoTotal;
    }
    
    // Función auxiliar para encontrar el vértice con clave mínima
    static int buscarMinimo(int[] key, boolean[] enMST, int V) {
        int min = Integer.MAX_VALUE;
        int minIndex = -1;
        
        for(int v = 0; v < V; v++) {
            if(!enMST[v] && key[v] < min) {
                min = key[v];
                minIndex = v;
            }
        }
        
        return minIndex;
    }
    
    // Implementación del algoritmo de Kruskal
    static int algoritmoKruskal(List<Arista> aristas, int V) {
        // Ordenar aristas por peso
        Collections.sort(aristas);
        
        // Inicializar Union-Find
        int[] parent = new int[V];
        for(int i = 0; i < V; i++) {
            parent[i] = i;
        }
        
        int costoTotal = 0;
        int aristasAgregadas = 0;
        List<String> aristasSeleccionadas = new ArrayList<>();
        
        for(Arista arista : aristas) {
            int raizOrigen = find(parent, arista.origen);
            int raizDestino = find(parent, arista.destino);
            
            // Si no forman ciclo, agregar la arista
            if(raizOrigen != raizDestino) {
                costoTotal += arista.peso;
                aristasAgregadas++;
                aristasSeleccionadas.add(arista.origen + " - " + arista.destino + 
                                        " (peso: " + arista.peso + ")");
                union(parent, raizOrigen, raizDestino);
                
                // Si ya tenemos V-1 aristas, el MST está completo
                if(aristasAgregadas == V - 1) {
                    break;
                }
            }
        }
        
        // Mostrar aristas seleccionadas
        System.out.println("\nAristas seleccionadas por Kruskal:");
        for(String arista : aristasSeleccionadas) {
            System.out.println("  " + arista);
        }
        
        return costoTotal;
    }
    
    // Función Find del Union-Find (con compresión de camino)
    static int find(int[] parent, int i) {
        if(parent[i] != i) {
            parent[i] = find(parent, parent[i]);
        }
        return parent[i];
    }
    
    // Función Union del Union-Find
    static void union(int[] parent, int x, int y) {
        parent[x] = y;
    }
    
    // Función para imprimir la matriz de adyacencia
    static void imprimirMatrizAdyacencia(int[][] matriz, int V) {
        // Encabezado
        System.out.print("    ");
        for(int i = 0; i < V; i++) {
            System.out.printf("%4d", i);
        }
        System.out.println();
        System.out.println("    " + "-".repeat(V * 4));
        
        // Filas
        for(int i = 0; i < V; i++) {
            System.out.printf("%2d |", i);
            for(int j = 0; j < V; j++) {
                if(matriz[i][j] == 0) {
                    System.out.print("   -");
                } else {
                    System.out.printf("%4d", matriz[i][j]);
                }
            }
            System.out.println();
        }
    }
}