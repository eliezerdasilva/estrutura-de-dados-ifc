package kruskal;

import java.util.*;

import grafo.Aresta;
import grafo.GrafoNaoDirigido;

public class Kruskal {
    
    public static void KRUSKAL(GrafoNaoDirigido G) {
        
        List<Aresta> T = new ArrayList<>();
        
        
        Map<String, String> pai = new HashMap<>();
        Map<String, Integer> rank = new HashMap<>();
        
        for (String v : G.vertices()) {
            CriaConjunto(v, pai, rank);
        }
        
        
        List<Aresta> arestasOrdenadas = new ArrayList<>();
        for (Aresta a : G.arestas()) {
            arestasOrdenadas.add(a);
        }
        
        Collections.sort(arestasOrdenadas, Comparator.comparingDouble(Aresta::getPeso));
        
        
        for (Aresta a : arestasOrdenadas) {
            String u = a.getOrigem();
            String v = a.getDestino();
            
            if (!BuscaConjunto(u, pai).equals(BuscaConjunto(v, pai))) {
                // Uniao(u,v)
                Uniao(u, v, pai, rank);
                // T ← T ∪ (u,v)
                T.add(a);
            }
        }
    }
    
    private static void CriaConjunto(String v, Map<String, String> pai, Map<String, Integer> rank) {
        pai.put(v, v);
        rank.put(v, 0);
    }
    
    private static String BuscaConjunto(String v, Map<String, String> pai) {
        if (!pai.get(v).equals(v)) {
            pai.put(v, BuscaConjunto(pai.get(v), pai));
        }
        return pai.get(v);
    }
    
    private static void Uniao(String u, String v, Map<String, String> pai, Map<String, Integer> rank) {
        String raizU = BuscaConjunto(u, pai);
        String raizV = BuscaConjunto(v, pai);
        
        if (!raizU.equals(raizV)) {
            if (rank.get(raizU) < rank.get(raizV)) {
                pai.put(raizU, raizV);
            } else if (rank.get(raizU) > rank.get(raizV)) {
                pai.put(raizV, raizU);
            } else {
                pai.put(raizV, raizU);
                rank.put(raizU, rank.get(raizU) + 1);
            }
        }
    }
}