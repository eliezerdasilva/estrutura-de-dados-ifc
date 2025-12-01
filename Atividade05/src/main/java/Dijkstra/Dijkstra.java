package Dijkstra;

import java.util.*;

import grafo.GrafoDirigido;

public class Dijkstra {
    
    // Implementação do RELAX conforme o pseudocódigo
    private static void relax(String u, String v, GrafoDirigido grafo, 
                            Map<String, Double> d, Map<String, String> pi) {
        double peso = grafo.getPesoAresta(u, v);
        if (d.get(v) > d.get(u) + peso) {
            d.put(v, d.get(u) + peso);
            pi.put(v, u);
        }
    }
    
    // Implementação do DIJKSTRA conforme o pseudocódigo
    public static Map<String, Object> dijkstra(GrafoDirigido grafo, String s) {
        // Inicialização
        Map<String, Double> d = new HashMap<>(); // distâncias
        Map<String, String> pi = new HashMap<>(); // predecessores
        Set<String> S = new HashSet<>(); // conjunto S
        PriorityQueue<String> Q = new PriorityQueue<>(Comparator.comparingDouble(d::get));
        
        
        for (String v : grafo.vertices()) {
            d.put(v, Double.POSITIVE_INFINITY);
            pi.put(v, null);
        }
        d.put(s, 0.0);
        
        // Inicializa Q com todos os vértices
        Q.addAll((Collection<? extends String>) grafo.vertices());
        
        // Algoritmo principal
        while (!Q.isEmpty()) {
            String u = Q.poll(); 
            S.add(u); 
            

            for (String v : grafo.adj(u)) {
                relax(u, v, grafo, d, pi);
                if (Q.contains(v)) {
                    Q.remove(v);
                    Q.add(v);
                }
            }
        }
        
        // Retorna os resultados
        Map<String, Object> resultado = new HashMap<>();
        resultado.put("distancias", d);
        resultado.put("predecessores", pi);
        return resultado;
    }
    
    // Método auxiliar para reconstruir o caminho mínimo
    public static List<String> reconstruirCaminho(Map<String, String> pi, String destino) {
        List<String> caminho = new ArrayList<>();
        String atual = destino;
        
        while (atual != null) {
            caminho.add(0, atual);
            atual = pi.get(atual);
        }
        
        return caminho;
    }
    
    public static void imprimirResultados(Map<String, Object> resultado, String origem) {
        @SuppressWarnings("unchecked")
        Map<String, Double> distancias = (Map<String, Double>) resultado.get("distancias");
        @SuppressWarnings("unchecked")
        Map<String, String> predecessores = (Map<String, String>) resultado.get("predecessores");
        
        System.out.println("Resultados do Dijkstra a partir de " + origem + ":");
        System.out.println("Vértice | Distância | Caminho Mínimo");
        System.out.println("--------|-----------|---------------");
        
        for (String vertice : distancias.keySet()) {
            double distancia = distancias.get(vertice);
            List<String> caminho = reconstruirCaminho(predecessores, vertice);
            
            if (distancia == Double.POSITIVE_INFINITY) {
                System.out.printf("%-7s | %-9s | %s%n", 
                    vertice, "∞", "Inalcançável");
            } else {
                System.out.printf("%-7s | %-9.2f | %s%n", 
                    vertice, distancia, String.join(" -> ", caminho));
            }
        }
    }
}