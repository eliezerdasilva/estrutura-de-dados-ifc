package atividade05;

import java.util.List;



public interface IGrafo {
	int getOrdem(); // quantidade de vértices

    int getTamanho(); // quantidade de arestas

    Iterable<String> vertices(); // todos os vértices

    Iterable<Aresta> arestas(); // todas as arestas

    void insereV(String v); // adiciona vértice

    void removeV(String v); // remove vértice e arestas

    // Novos métodos para Dijkstra
    void insereA(String u, String v, double peso);
    
    double getPesoAresta(String u, String v);

    void removeA(Aresta e); // remove aresta

    Iterable<String> adj(String v); // adjacentes a v

    Aresta getA(String u, String v); // retorna aresta entre u e v

    int grauE(String v); // grau de entrada (dirigido)

    int grauS(String v); // grau de saída (dirigido)

    int grau(String v); // grau total (não-dirigido)

    List<String> verticesA(Aresta e); // retorna vértices da aresta

    String oposto(String v, Aresta e); // retorna o vértice oposto a v na aresta

    Iterable<Aresta> arestasE(String v); // arestas de entrada

    Iterable<Aresta> arestasS(String v); // arestas de saída
}
