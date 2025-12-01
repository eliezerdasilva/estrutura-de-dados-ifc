package atividade01;

public class MainAtividade01 {
    public static void main(String[] args) {
        GrafoDirigido g1 = new GrafoDirigido();
        g1.insereA("A", "B");
        g1.insereA("B", "C");
        g1.insereA("C", "A");

        System.out.println(g1.getAdjacencia().toString());

        System.out.println("Grafo Dirigido:");
        System.out.println("Vértices: " + g1.vertices());
        System.out.println("Arestas: " + g1.arestas());
        System.out.println("Adj de B: " + g1.adj("B"));
        System.out.println("grauE(C): " + g1.grauE("C"));
        System.out.println("grauS(B): " + g1.grauS("B"));

        GrafoNaoDirigido g2 = new GrafoNaoDirigido();
        g2.insereA("1", "2");
        g2.insereA("2", "3");

        System.out.println("\nGrafo Não Dirigido:");
        System.out.println("Vértices: " + g2.vertices());
        System.out.println("Arestas: " + g2.arestas());
        System.out.println("Adj de 2: " + g2.adj("2"));
        System.out.println("grau(2): " + g2.grau("2"));
    }
}
