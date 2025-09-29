import java.util.*;

public class Ejercicio8_EnrutadorRed {
    
    static class Computadora {
        String nombre;
        int id;
        
        Computadora(int id, String nombre) {
            this.id = id;
            this.nombre = nombre;
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Crear red de computadoras
        int numComputadoras = 6;
        Computadora[] red = new Computadora[numComputadoras];
        
        red[0] = new Computadora(0, "PC_A");
        red[1] = new Computadora(1, "PC_B");
        red[2] = new Computadora(2, "PC_C");
        red[3] = new Computadora(3, "PC_D");
        red[4] = new Computadora(4, "PC_E");
        red[5] = new Computadora(5, "PC_F");
        
        // Matriz de ancho de banda (Mbps)
        // Usamos el ancho de banda directamente (mayor = mejor)
        int[][] anchoBanda = new int[numComputadoras][numComputadoras];
        
        // Definir conexiones con ancho de banda
        anchoBanda[0][1] = 100; // A-B: 100 Mbps
        anchoBanda[0][2] = 50;  // A-C: 50 Mbps
        anchoBanda[1][2] = 80;  // B-C: 80 Mbps
        anchoBanda[1][3] = 120; // B-D: 120 Mbps
        anchoBanda[2][3] = 60;  // C-D: 60 Mbps
        anchoBanda[2][4] = 90;  // C-E: 90 Mbps
        anchoBanda[3][4] = 150; // D-E: 150 Mbps
        anchoBanda[3][5] = 70;  // D-F: 70 Mbps
        anchoBanda[4][5] = 110; // E-F: 110 Mbps
        
        // Hacer la matriz simétrica (red no dirigida)
        for(int i = 0; i < numComputadoras; i++) {
            for(int j = 0; j < numComputadoras; j++) {
                if(anchoBanda[i][j] > 0) {
                    anchoBanda[j][i] = anchoBanda[i][j];
                }
            }
        }
        
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║   SIMULADOR DE ENRUTADOR DE RED            ║");
        System.out.println("╚════════════════════════════════════════════╝\n");
        
        System.out.println("Red de " + numComputadoras + " computadoras:\n");
        for(int i = 0; i < numComputadoras; i++) {
            System.out.println("  [" + i + "] " + red[i].nombre);
        }
        
        System.out.println("\nConexiones de red (ancho de banda en Mbps):\n");
        for(int i = 0; i < numComputadoras; i++) {
            for(int j = i + 1; j < numComputadoras; j++) {
                if(anchoBanda[i][j] > 0) {
                    System.out.println("  " + red[i].nombre + " ←→ " + red[j].nombre + 
                                     " : " + anchoBanda[i][j] + " Mbps");
                }
            }
        }
        
        // Interacción con el usuario
        while(true) {
            System.out.println("\n" + "=".repeat(45));
            System.out.print("Ingrese ID de origen (0-" + (numComputadoras-1) + ", -1 para salir): ");
            int origen = scanner.nextInt();
            
            if(origen == -1) {
                System.out.println("\n¡Hasta luego!");
                break;
            }
            
            if(origen < 0 || origen >= numComputadoras) {
                System.out.println("❌ ID inválido");
                continue;
            }
            
            System.out.print("Ingrese ID de destino (0-" + (numComputadoras-1) + "): ");
            int destino = scanner.nextInt();
            
            if(destino < 0 || destino >= numComputadoras) {
                System.out.println("❌ ID inválido");
                continue;
            }
            
            if(origen == destino) {
                System.out.println("❌ Origen y destino no pueden ser iguales");
                continue;
            }
            
            // Encontrar ruta más rápida
            rutaMasRapida(anchoBanda, red, origen, destino, numComputadoras);
        }
        
        scanner.close();
    }
    
    static void rutaMasRapida(int[][] anchoBanda, Computadora[] red, int origen, 
                             int destino, int V) {
        // Usar Dijkstra modificado para maximizar ancho de banda
        // En lugar de minimizar distancia, maximizamos el ancho de banda mínimo del camino
        
        int[] maxBandwidth = new int[V];
        int[] parent = new int[V];
        boolean[] visitado = new boolean[V];
        
        Arrays.fill(maxBandwidth, 0);
        Arrays.fill(parent, -1);
        
        maxBandwidth[origen] = Integer.MAX_VALUE;
        
        for(int count = 0; count < V; count++) {
            int u = maxBandwidthVertex(maxBandwidth, visitado, V);
            
            if(u == -1) break;
            
            visitado[u] = true;
            
            // Actualizar ancho de banda de vecinos
            for(int v = 0; v < V; v++) {
                if(!visitado[v] && anchoBanda[u][v] > 0) {
                    // El ancho de banda del camino es el mínimo entre:
                    // - el ancho de banda máximo hasta u
                    // - el ancho de banda de la conexión u-v
                    int nuevoAnchoBanda = Math.min(maxBandwidth[u], anchoBanda[u][v]);
                    
                    if(nuevoAnchoBanda > maxBandwidth[v]) {
                        maxBandwidth[v] = nuevoAnchoBanda;
                        parent[v] = u;
                    }
                }
            }
        }
        
        // Mostrar resultado
        System.out.println("\n╔════════════════ RESULTADO ════════════════╗");
        
        if(maxBandwidth[destino] == 0) {
            System.out.println("║ ❌ No hay ruta disponible                ║");
            System.out.println("╚═══════════════════════════════════════════╝");
            return;
        }
        
        // Reconstruir camino
        List<Integer> camino = new ArrayList<>();
        int actual = destino;
        
        while(actual != -1) {
            camino.add(0, actual);
            actual = parent[actual];
        }
        
        System.out.println("║                                           ║");
        System.out.print("║  Ruta: ");
        for(int i = 0; i < camino.size(); i++) {
            System.out.print(red[camino.get(i)].nombre);
            if(i < camino.size() - 1) {
                System.out.print(" → ");
            }
        }
        System.out.println();
        
        System.out.println("║                                           ║");
        System.out.println("║  Ancho de banda disponible: " + 
                         maxBandwidth[destino] + " Mbps");
        
        // Mostrar detalles del camino
        System.out.println("║                                           ║");
        System.out.println("║  Detalle de conexiones:                   ║");
        for(int i = 0; i < camino.size() - 1; i++) {
            int u = camino.get(i);
            int v = camino.get(i + 1);
            System.out.println("║    " + red[u].nombre + " → " + red[v].nombre + 
                             ": " + anchoBanda[u][v] + " Mbps");
        }
        
        System.out.println("║                                           ║");
        System.out.println("╚═══════════════════════════════════════════╝");
    }
    
    static int maxBandwidthVertex(int[] maxBandwidth, boolean[] visitado, int V) {
        int max = -1;
        int maxIndex = -1;
        
        for(int v = 0; v < V; v++) {
            if(!visitado[v] && maxBandwidth[v] > max) {
                max = maxBandwidth[v];
                maxIndex = v;
            }
        }
        
        return maxIndex;
    }
}
