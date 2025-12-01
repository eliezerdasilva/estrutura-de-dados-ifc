package FloydWarshall;

import java.util.*;

import grafo.GrafoDirigido;

public class FloydWarshall {
    
   
    public static Map<String, Object> floydWarshall(GrafoDirigido grafo) {
        List<String> vertices = new ArrayList<>();
        for (String v : grafo.vertices()) {
            vertices.add(v);
        }
        int n = vertices.size();
        
        // Matrizes de distâncias e predecessores
        double[][] d = new double[n][n];  // distâncias
        String[][] pi = new String[n][n]; // predecessores
        
        // INICIALIZAÇÃO (linhas 1-8 do pseudocódigo)
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    d[i][j] = 0.0;  // Distância de um vértice para ele mesmo é 0
                    pi[i][j] = vertices.get(i);
                } else {
                    String vi = vertices.get(i);
                    String vj = vertices.get(j);
                    double peso = grafo.getPesoAresta(vi, vj);
                    
                    if (peso != Double.POSITIVE_INFINITY) {
                        d[i][j] = peso;
                        pi[i][j] = vertices.get(i);  
                    } else {
                        d[i][j] = Double.POSITIVE_INFINITY;
                        pi[i][j] = null;
                    }
                }
            }
        }
        
        // ALGORITMO PRINCIPAL (linhas 10-18 do pseudocódigo)
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (d[i][k] != Double.POSITIVE_INFINITY && 
                        d[k][j] != Double.POSITIVE_INFINITY &&
                        d[i][k] + d[k][j] < d[i][j]) {
                        
                        d[i][j] = d[i][k] + d[k][j];
                        pi[i][j] = pi[k][j];
                    }
                }
            }
        }
        
      
        Map<String, Object> resultado = new HashMap<>();
        resultado.put("distancias", d);
        resultado.put("predecessores", pi);
        resultado.put("vertices", vertices);
        
        return resultado;
    }
    
    // Método para reconstruir o caminho entre dois vértices
    public static List<String> reconstruirCaminho(String[][] pi, List<String> vertices, 
                                                 String origem, String destino) {
        int i = vertices.indexOf(origem);
        int j = vertices.indexOf(destino);
        
        if (pi[i][j] == null) {
            return new ArrayList<>(); // Não há caminho
        }
        
        List<String> caminho = new ArrayList<>();
        caminho.add(destino);
        
        String atual = pi[i][j];
        while (!atual.equals(origem)) {
            caminho.add(0, atual);
            int idxAtual = vertices.indexOf(atual);
            atual = pi[i][idxAtual];
        }
        caminho.add(0, origem);
        
        return caminho;
    }
    
    // Método para imprimir a matriz de distâncias
    public static void imprimirMatrizDistancias(double[][] d, List<String> vertices) {
        System.out.println("MATRIZ DE DISTÂNCIAS:");
        System.out.print("       ");
        for (String v : vertices) {
            System.out.printf("%-8s", v);
        }
        System.out.println();
        
        for (int i = 0; i < vertices.size(); i++) {
            System.out.printf("%-6s ", vertices.get(i));
            for (int j = 0; j < vertices.size(); j++) {
                if (d[i][j] == Double.POSITIVE_INFINITY) {
                    System.out.printf("%-8s", "∞");
                } else {
                    System.out.printf("%-8.2f", d[i][j]);
                }
            }
            System.out.println();
        }
    }
    
    // Método para imprimir a matriz de predecessores
    public static void imprimirMatrizPredecessores(String[][] pi, List<String> vertices) {
        System.out.println("\nMATRIZ DE PREDECESSORES:");
        System.out.print("       ");
        for (String v : vertices) {
            System.out.printf("%-8s", v);
        }
        System.out.println();
        
        for (int i = 0; i < vertices.size(); i++) {
            System.out.printf("%-6s ", vertices.get(i));
            for (int j = 0; j < vertices.size(); j++) {
                System.out.printf("%-8s", pi[i][j] != null ? pi[i][j] : "null");
            }
            System.out.println();
        }
    }
    
    // Método para imprimir todos os caminhos
    public static void imprimirTodosCaminhos(Map<String, Object> resultado) {
        @SuppressWarnings("unchecked")
        List<String> vertices = (List<String>) resultado.get("vertices");
        @SuppressWarnings("unchecked")
        String[][] pi = (String[][]) resultado.get("predecessores");
        
        System.out.println("\nCAMINHOS MAIS CURTOS ENTRE TODOS OS PARES:");
        System.out.println("==========================================");
        
        for (int i = 0; i < vertices.size(); i++) {
            for (int j = 0; j < vertices.size(); j++) {
                if (i != j) {
                    List<String> caminho = reconstruirCaminho(pi, vertices, 
                                                            vertices.get(i), vertices.get(j));
                    if (!caminho.isEmpty()) {
                        System.out.printf("%s → %s: %s%n", 
                            vertices.get(i), vertices.get(j), String.join(" → ", caminho));
                    } else {
                        System.out.printf("%s → %s: Não há caminho%n", 
                            vertices.get(i), vertices.get(j));
                    }
                }
            }
        }
    }
    
    // Método para detectar ciclos negativos
    public static boolean temCicloNegativo(double[][] d) {
        for (int i = 0; i < d.length; i++) {
            if (d[i][i] < 0) {
                return true;
            }
        }
        return false;
    }
}