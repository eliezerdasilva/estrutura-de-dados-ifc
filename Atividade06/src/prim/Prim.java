package prim;

import java.util.*;

import grafo.IGrafo;

public class Prim {
    
   
    public static void PRIM(IGrafo G, String r) {
       
        Map<String, String> rho = new HashMap<>();  
        Map<String, Double> chave = new HashMap<>();
        
        //pseudocódigo
        for (String v : G.vertices()) {
          
            rho.put(v, null);
            chave.put(v, Double.POSITIVE_INFINITY);
        }
        chave.put(r, 0.0);
        
     
        List<String> Q = new ArrayList<>();
        for (String v : G.vertices()) {
            Q.add(v);
        }
       
        while (!Q.isEmpty()) {
            String u = REMOVE_MINIMO(Q, chave);
            
            for (String v : (Iterable<String>) G.adj(u)) {
                
                if (Q.contains(v)) {
                    double w_uv = G.getPesoAresta(u, v);
                    if (w_uv < chave.get(v)) {
                        
                        rho.put(v, u);
                       
                        chave.put(v, w_uv);
                    }
                }
            }
        }
        
        imprimirResultado(rho, chave, r);
    }
    
   
    private static String REMOVE_MINIMO(List<String> Q, Map<String, Double> chave) {
        String minimo = Q.get(0);
        double menorChave = chave.get(minimo);
        
        for (String v : Q) {
            if (chave.get(v) < menorChave) {
                menorChave = chave.get(v);
                minimo = v;
            }
        }
        
        Q.remove(minimo);
        return minimo;
    }
    
   
    private static void imprimirResultado(Map<String, String> rho, Map<String, Double> chave, String raiz) {
        System.out.println("Árvore Geradora Mínima (MST):");
        double pesoTotal = 0.0;
        
        for (String v : rho.keySet()) {
            String u = rho.get(v);
            if (u != null) {
                System.out.println("  " + u + " -- " + v + " (peso: " + chave.get(v) + ")");
                pesoTotal += chave.get(v);
            }
        }
        
        System.out.println("Peso total: " + pesoTotal);
        System.out.println("Raiz: " + raiz);
    }
}