package com.atividade03;

import java.util.*;

public class UnionFind {
    private Map<String, String> parent = new HashMap<>();
    private Map<String, Integer> rank = new HashMap<>();

    // MAKE-SET: cria um conjunto para cada vértice
    public void makeSet(String v) {
        parent.put(v, v);
        rank.put(v, 0);
    }

    // FIND-SET: encontra o representante do conjunto
    public String findSet(String v) {
        if (!parent.get(v).equals(v)) {
            parent.put(v, findSet(parent.get(v))); // Path compression
        }
        return parent.get(v);
    }

    // UNION: une dois conjuntos
    public void union(String u, String v) {
        String rootU = findSet(u);
        String rootV = findSet(v);

        if (!rootU.equals(rootV)) {
            // Union by rank
            if (rank.get(rootU) < rank.get(rootV)) {
                parent.put(rootU, rootV);
            } else if (rank.get(rootU) > rank.get(rootV)) {
                parent.put(rootV, rootU);
            } else {
                parent.put(rootV, rootU);
                rank.put(rootU, rank.get(rootU) + 1);
            }
        }
    }

    // Retorna todos os representantes únicos (componentes)
    public Set<String> getRepresentatives() {
        Set<String> reps = new HashSet<>();
        for (String v : parent.keySet()) {
            reps.add(findSet(v));
        }
        return reps;
    }

    // Retorna os vértices de cada componente
    public Map<String, List<String>> getComponents() {
        Map<String, List<String>> components = new HashMap<>();

        for (String v : parent.keySet()) {
            String rep = findSet(v);
            components.putIfAbsent(rep, new ArrayList<>());
            components.get(rep).add(v);
        }

        return components;
    }
}