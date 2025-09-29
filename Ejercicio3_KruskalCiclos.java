import java.util.*;

public class Ejercicio3_KruskalCiclos {
    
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
    
    static class UnionFind {
        int[] parent;
        int[] rank;
        
        UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            for(int i = 0; i < n; i++) {
                parent[i] = i;
                rank[i] = 0;
            }
        }
        
        int find(int x) {
            if(parent[x] != x) {
                parent[x] = find(parent[x]); // Compresión de camino
            }
            return parent[x];
        }
        
        // Retorna true si se hizo union, false si ya estaban en el mismo conjunto (ciclo)
        boolean union(int x, int y) {
            int raizX = find(x);
            int raizY = find(y);
            
            if(raizX == raizY) {
                return false; // Ya están en el mismo conjunto = formaría ciclo
            }
            
            // Union por rango
            if(rank[raizX] < rank[raizY]) {
                parent[raizX] = raizY;
            } else if(rank[raizX] > rank[raizY]) {
                parent[raizY] = raizX;
            } else {
                parent[raizY] = raizX;
                rank[raizX]++;
            }
            
            return true; // Union exitosa
        }
    }
    
    public static void main(String[] args) {
        int V = 6;
        List<Arista> aristas = new ArrayList<>();
        
        // Crear un grafo ponderado
        aristas.add(new Arista(0, 1, 4));
        aristas.add(new Arista(0, 2, 3));
        aristas.add(new Arista(1, 2, 1));
        aristas.add(new Arista(1, 3, 2));
        aristas.add(new Arista(2, 3, 4));
        aristas.add(new Arista(3, 4, 2));
        aristas.add(new Arista(4, 5, 6));
        aristas.add(new Arista(1, 4, 7));
        aristas.add(new Arista(2, 5, 5));
        
        System.out.println("=== ALGORITMO DE KRUSKAL CON CONTADOR DE CICLOS ===\n");
        System.out.println("Grafo con " + V + " vértices y " + aristas.size() + " aristas:\n");
        
        System.out.println("Aristas del grafo:");
        for(Arista a : aristas) {
            System.out.println("  " + a.origen + " - " + a.destino + " (peso: " + a.peso + ")");
        }
        
        kruskalConCiclos(aristas, V);
    }
    
    static void kruskalConCiclos(List<Arista> aristas, int V) {
        // Ordenar aristas por peso
        Collections.sort(aristas);
        
        UnionFind uf = new UnionFind(V);
        List<Arista> mst = new ArrayList<>();
        int costoTotal = 0;
        int ciclosEvitados = 0;
        
        System.out.println("\n--- Proceso de construcción del MST ---\n");
        
        for(Arista arista : aristas) {
            // Intentar agregar la arista
            if(uf.union(arista.origen, arista.destino)) {
                // Union exitosa - no forma ciclo
                mst.add(arista);
                costoTotal += arista.peso;
                System.out.println("✓ Agregada: " + arista.origen + " - " + arista.destino + 
                                 " (peso: " + arista.peso + ")");
                
                // Si ya tenemos V-1 aristas, terminamos
                if(mst.size() == V - 1) {
                    break;
                }
            } else {
                // Ya estaban en el mismo conjunto - formaría ciclo
                ciclosEvitados++;
                System.out.println("✗ Rechazada: " + arista.origen + " - " + arista.destino + 
                                 " (peso: " + arista.peso + ") - Formaría CICLO");
            }
        }
        
        // Mostrar resultados
        System.out.println("\n=== RESULTADOS ===");
        System.out.println("\nÁrbol de Expansión Mínima (MST):");
        for(Arista a : mst) {
            System.out.println("  " + a.origen + " - " + a.destino + " (peso: " + a.peso + ")");
        }
        
        System.out.println("\nCosto total del MST: " + costoTotal);
        System.out.println("Aristas en el MST: " + mst.size());
        System.out.println("Ciclos evitados: " + ciclosEvitados);
    }
}
