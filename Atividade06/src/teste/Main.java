package teste;

import java.util.List;

import grafo.GrafoNaoDirigido;
import kruskal.Kruskal;
import prim.Prim;

public class Main {
    public static void main(String[] args) {
    	
    	// teste de prim
    	System.out.println("---------------Prim---------------");
        GrafoNaoDirigido grafo = new GrafoNaoDirigido();  
        grafo.insereV("A");
        grafo.insereV("B");
        grafo.insereV("C");
        grafo.insereV("D");
        grafo.insereV("E");      
       
        grafo.insereA("A", "B", 4.0);
        grafo.insereA("A", "C", 2.0);
        grafo.insereA("B", "C", 1.0);
        grafo.insereA("B", "D", 5.0);
        grafo.insereA("C", "D", 8.0);
        grafo.insereA("C", "E", 10.0);
        grafo.insereA("D", "E", 2.0);
        
        
        System.out.println("Executando algoritmo de Prim...");
        Prim.PRIM(grafo, "A");
        
        System.out.println("\nTestando com outro vértice raiz:");
        Prim.PRIM(grafo, "C");
        
        System.out.println("--------------Kruskal---------------");
        //Teste de Kruskall
        GrafoNaoDirigido grafoKruskal = new GrafoNaoDirigido();
        
        grafoKruskal.insereV("A");
        grafoKruskal.insereV("B");
        grafoKruskal.insereV("C");
        grafoKruskal.insereV("D");
        grafoKruskal.insereV("E");
      
        grafoKruskal.insereA("A", "B", 4.0);
        grafoKruskal.insereA("A", "C", 2.0);
        grafoKruskal.insereA("B", "C", 1.0);
        grafoKruskal.insereA("B", "D", 5.0);
        grafoKruskal.insereA("C", "D", 8.0);
        grafoKruskal.insereA("C", "E", 10.0);
        grafoKruskal.insereA("D", "E", 2.0);
        
        System.out.println("Executando algoritmo de Kruskal...");
        Kruskal.KRUSKAL(grafoKruskal);
        System.out.println("----------------------------");
       
    }
}