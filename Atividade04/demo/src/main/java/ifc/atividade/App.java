package ifc.atividade;

import java.util.List;

public class App {
    public static void main(String[] args) {
        // Teste com grafo euleriano
        GrafoNaoDirigido grafo = new GrafoNaoDirigido();

        // Criar um ciclo euleriano: A-B-C-D-A
        grafo.insereA("A", "B");
        grafo.insereA("B", "C");
        grafo.insereA("C", "D");
        grafo.insereA("D", "A");

        System.out.println("=== TESTE ALGORITMO HIERHOLZER ===");
        System.out.println("Grafo é euleriano? " + AlgoritmoHierholzer.isEuleriano(grafo));

        AlgoritmoHierholzer hierholzer = new AlgoritmoHierholzer();
        List<String> ciclo = hierholzer.encontrarCicloEuleriano(grafo);

        System.out.println("Ciclo Euleriano encontrado: " + ciclo);

        
    }
}
