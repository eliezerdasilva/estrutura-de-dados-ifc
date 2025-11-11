package com.atividade03;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GrafoDirigido implements IGrafo {
    private Map<String, List<Aresta>> adjacencia = new HashMap<>();

    // GETTER E SETTER PARA TESTE
    public Map<String, List<Aresta>> getAdjacencia() {
        return this.adjacencia;
    }

    public void setAdjacencia(Map<String, List<Aresta>> adjacencia) {
        this.adjacencia = adjacencia;
    }

    public int getOrdem() {
        return adjacencia.size();
    }

    public int getTamanho() {
        return (int) arestas().spliterator().getExactSizeIfKnown();
    }

    public Iterable<String> vertices() {
        return adjacencia.keySet();
    }

    public Iterable<Aresta> arestas() {
        List<Aresta> todas = new ArrayList<>();
        for (List<Aresta> lista : adjacencia.values()) {
            todas.addAll(lista);
        }
        return todas;
    }

    public void insereV(String v) {
        adjacencia.putIfAbsent(v, new ArrayList<>());
    }

    public void removeV(String v) {
        adjacencia.remove(v);
        for (List<Aresta> lista : adjacencia.values()) {
            lista.removeIf(e -> e.getDestino().equals(v));
        }
    }

    public void insereA(String u, String v) {
        insereV(u);
        insereV(v);
        adjacencia.get(u).add(new Aresta(u, v));
    }

    public void removeA(Aresta e) {
        adjacencia.get(e.getOrigem()).remove(e);
    }

    public Iterable<String> adj(String v) {
        List<String> adj = new ArrayList<>();
        for (Aresta e : adjacencia.getOrDefault(v, List.of())) {
            adj.add(e.getDestino());
        }
        return adj;
    }

    public Aresta getA(String u, String v) {
        for (Aresta e : adjacencia.getOrDefault(u, List.of())) {
            if (e.getDestino().equals(v))
                return e;
        }
        return null;
    }

    public int grauE(String v) {
        int grau = 0;
        for (List<Aresta> lista : adjacencia.values()) {
            for (Aresta e : lista) {
                if (e.getDestino().equals(v))
                    grau++;
            }
        }
        return grau;
    }

    public int grauS(String v) {
        return adjacencia.getOrDefault(v, List.of()).size();
    }

    public int grau(String v) {
        return grauE(v) + grauS(v);
    }

    public List<String> verticesA(Aresta e) {
        return List.of(e.getOrigem(), e.getDestino());
    }

    public String oposto(String v, Aresta e) {
        if (v.equals(e.getOrigem()))
            return e.getDestino();
        if (v.equals(e.getDestino()))
            return e.getOrigem();
        return null;
    }

    public Iterable<Aresta> arestasE(String v) {
        List<Aresta> entrada = new ArrayList<>();
        for (List<Aresta> lista : adjacencia.values()) {
            for (Aresta e : lista) {
                if (e.getDestino().equals(v))
                    entrada.add(e);
            }
        }
        return entrada;
    }

    public Iterable<Aresta> arestasS(String v) {
        return adjacencia.getOrDefault(v, List.of());
    }

    private static GrafoDirigido converterParaDirigido(GrafoNaoDirigido grafoNaoDirigido) {
        GrafoDirigido grafoDirigido = new GrafoDirigido();

        for (String vertice : grafoNaoDirigido.vertices()) {
            grafoDirigido.insereV(vertice);
        }

        for (String vertice : grafoNaoDirigido.vertices()) {
            for (String vizinho : grafoNaoDirigido.adj(vertice)) {
                grafoDirigido.insereA(vertice, vizinho);
                grafoDirigido.insereA(vizinho, vertice);
            }
        }

        return grafoDirigido;
    }

    public boolean isConexoDirigido(GrafoDirigido grafo) {
        if (grafo.getOrdem() == 0)
            return true;

        for (String origem : grafo.vertices()) {
            AlgoritmosBFSeDFS algoritmos = new AlgoritmosBFSeDFS(grafo);
            algoritmos.BFS(origem);

            for (String vertice : grafo.vertices()) {
                if (algoritmos.info.get(vertice).distancia == Integer.MAX_VALUE) {
                    return false;
                }
            }
        }
        return true;
    }
}
