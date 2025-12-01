package teste;

import java.util.Collections;
import java.util.List;

import conjuntosDisjuntos.ConjuntosDisjuntos;
import grafo.GrafoDirigido;
import grafo.GrafoNaoDirigido;

public class App {
    public static void main(String[] args) {
        GrafoDirigido g1 = new GrafoDirigido();
        g1.insereA("A", "B");
        g1.insereA("B", "C");
        g1.insereA("C", "A");

        System.out.println(g1.getAdjacencia().toString());

        System.out.println("Grafo Dirigido:");
        // Atividade 03 A
        System.out.println("É conexo:" + g1.isConexoDirigido(g1));
        System.out.println("Vértices: " + g1.vertices());
        System.out.println("Arestas: " + g1.arestas());
        System.out.println("Adj de B: " + g1.adj("B"));
        System.out.println("grauE(C): " + g1.grauE("C"));
        System.out.println("grauS(B): " + g1.grauS("B"));

        GrafoNaoDirigido g2 = new GrafoNaoDirigido();
        g2.insereA("1", "2");
        g2.insereA("2", "3");

        System.out.println("\nGrafo Não Dirigido:");
        // Atividade 03 A
        System.out.println("Ë conexo:" + g2.isConexoDirigido(g2));
        System.out.println("Vértices: " + g2.vertices());
        System.out.println("Arestas: " + g2.arestas());
        System.out.println("Adj de 2: " + g2.adj("2"));
        System.out.println("grau(2): " + g2.grau("2"));

        // Atividade 03 B

        GrafoNaoDirigido G3 = new GrafoNaoDirigido();

        // Componente 1: A-B-C-D
        G3.insereA("A", "B");
        G3.insereA("B", "C");
        G3.insereA("C", "D");

        // Componente 2: E-F
        G3.insereA("E", "F");

        // Vértice isolado
        G3.insereV("G");

        System.out.println("=== ALGORITMO UNION-FIND ===");
        ConjuntosDisjuntos resultado = ConjuntosDisjuntos.encontrarComponentes(G3);
        exibirResultados(resultado);

    }

    public static void exibirResultados(ConjuntosDisjuntos resultado) {
        // 1. Verificar se é conexo
        System.out.println("1. O grafo é conexo? " +
                (resultado.isConexo ? "SIM" : "NÃO"));

        // 2. Número de componentes
        System.out.println("2. Número de componentes conexas: " + resultado.numComponentes);

        // 3. Vértices de cada componente
        System.out.println("3. Componentes encontradas:");
        int compNum = 1;
        for (List<String> componente : resultado.componentes.values()) {
            Collections.sort(componente); // Ordenar para melhor visualização
            System.out.println("   Componente " + compNum + ": " + componente);
            compNum++;
        }
    }
}
