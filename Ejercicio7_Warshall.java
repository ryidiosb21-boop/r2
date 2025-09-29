import java.util.*;

public class Ejercicio7_Warshall {
    
    public static void main(String[] args) {
        int V = 5;
        String[] nombres = {"A", "B", "C", "D", "E"};
        
        // Crear matriz de adyacencia (grafo dirigido)
        int[][] grafo = {
            {1, 1, 0, 0, 0}, // A -> A, B
            {0, 1, 1, 0, 0}, // B -> B, C
            {1, 0, 1, 0, 0}, // C -> A, C
            {0, 0, 0, 1, 1}, // D -> D, E
            {0, 0, 0, 1, 1}  // E -> D, E
        };
        
        System.out.println("=== ALGORITMO DE WARSHALL ===\n");
        System.out.println("Grafo dirigido con " + V + " vértices:\n");
        
        // Mostrar aristas del grafo
        for(int i = 0; i < V; i++) {
            for(int j = 0; j < V; j++) {
                if(grafo[i][j] == 1 && i != j) {
                    System.out.println("  " + nombres[i] + " → " + nombres[j]);
                }
            }
        }
        
        System.out.println("\nMatriz de adyacencia inicial:");
        imprimirMatriz(grafo, nombres);
        
        // Ejecutar Warshall
        int[][] alcanzabilidad = warshall(grafo, V);
        
        System.out.println("\n=== MATRIZ DE ALCANZABILIDAD ===");
        imprimirMatriz(alcanzabilidad, nombres);
        
        // Encontrar componentes fuertemente conexos
        System.out.println("\n=== COMPONENTES FUERTEMENTE CONEXOS ===\n");
        encontrarComponentesFuertementeConexos(alcanzabilidad, V, nombres);
    }
    
    static int[][] warshall(int[][] grafo, int V) {
        // Copiar la matriz original
        int[][] alcanzabilidad = new int[V][V];
        for(int i = 0; i < V; i++) {
            for(int j = 0; j < V; j++) {
                alcanzabilidad[i][j] = grafo[i][j];
            }
        }
        
        // Algoritmo de Warshall
        for(int k = 0; k < V; k++) {
            for(int i = 0; i < V; i++) {
                for(int j = 0; j < V; j++) {
                    // Si hay camino de i a k Y de k a j, entonces hay camino de i a j
                    alcanzabilidad[i][j] = alcanzabilidad[i][j] | 
                                          (alcanzabilidad[i][k] & alcanzabilidad[k][j]);
                }
            }
        }
        
        return alcanzabilidad;
    }
    
    static void encontrarComponentesFuertementeConexos(int[][] alcanzabilidad, int V, String[] nombres) {
        boolean[] visitado = new boolean[V];
        List<List<String>> componentes = new ArrayList<>();
        
        for(int i = 0; i < V; i++) {
            if(!visitado[i]) {
                List<String> componente = new ArrayList<>();
                
                // Un componente fuertemente conexo: todos los vértices deben ser 
                // mutuamente alcanzables
                for(int j = 0; j < V; j++) {
                    if(!visitado[j] && alcanzabilidad[i][j] == 1 && alcanzabilidad[j][i] == 1) {
                        componente.add(nombres[j]);
                        visitado[j] = true;
                    }
                }
                
                if(!componente.isEmpty()) {
                    componentes.add(componente);
                }
            }
        }
        
        // Imprimir componentes
        System.out.println("Se encontraron " + componentes.size() + " componente(s) fuertemente conexo(s):\n");
        
        for(int i = 0; i < componentes.size(); i++) {
            System.out.print("Componente " + (i + 1) + ": {");
            List<String> comp = componentes.get(i);
            for(int j = 0; j < comp.size(); j++) {
                System.out.print(comp.get(j));
                if(j < comp.size() - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("}");
        }
        
        // Explicación de los componentes
        System.out.println("\nExplicación:");
        for(List<String> comp : componentes) {
            if(comp.size() > 1) {
                System.out.print("- Los vértices ");
                for(int i = 0; i < comp.size(); i++) {
                    System.out.print(comp.get(i));
                    if(i < comp.size() - 2) {
                        System.out.print(", ");
                    } else if(i == comp.size() - 2) {
                        System.out.print(" y ");
                    }
                }
                System.out.println(" son mutuamente alcanzables.");
            } else {
                System.out.println("- El vértice " + comp.get(0) + 
                                 " forma un componente individual.");
            }
        }
    }
    
    static void imprimirMatriz(int[][] matriz, String[] nombres) {
        System.out.print("\n     ");
        for(int i = 0; i < matriz.length; i++) {
            System.out.printf("%3s", nombres[i]);
        }
        System.out.println();
        
        for(int i = 0; i < matriz.length; i++) {
            System.out.printf("%3s: ", nombres[i]);
            for(int j = 0; j < matriz[i].length; j++) {
                System.out.printf("%3d", matriz[i][j]);
            }
            System.out.println();
        }
    }
}
