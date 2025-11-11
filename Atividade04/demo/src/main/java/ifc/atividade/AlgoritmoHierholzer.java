package ifc.atividade;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AlgoritmoHierholzer {

    // Estruturas auxiliares para o algoritmo
    private Map<String, Aresta> EulerEdge = new HashMap<>();
    private Map<Aresta, Aresta> nextEdge = new HashMap<>();
    private Map<Aresta, Aresta> prevEdge = new HashMap<>();

    public List<String> encontrarCicloEuleriano(GrafoNaoDirigido grafo) {
        // Reset das estruturas
        EulerEdge.clear();
        nextEdge.clear();
        prevEdge.clear();

        // Criar uma cópia do grafo para não modificar o original
        GrafoNaoDirigido grafoCopia = copiarGrafo(grafo);

        // Encontrar um vértice inicial (qualquer vértice com arestas)
        String s = encontrarVerticeInicial(grafoCopia);
        if (s == null)
            return new ArrayList<>();

        // Inicialização
        List<String> V_visit = new ArrayList<>();
        V_visit.add(s);
        int nV_visit = 1;
        int k = 0;

        while (k < nV_visit) {
            String u = V_visit.get(k);

            // Enquanto há arestas incidentes a u
            while (temArestasIncidentes(grafoCopia, u)) {
                // e0 primeira aresta incidente a u
                Aresta e0 = primeiraArestaIncidente(grafoCopia, u);
                String v = oposto(u, e0);

                // Remove a aresta e0 do grafo
                grafoCopia.removeA(e0);
                Aresta e1 = e0;

                while (!v.equals(u)) {
                    // Se v não está em V_visit
                    if (!V_visit.contains(v)) {
                        nV_visit++;
                        V_visit.add(v);
                    }

                    // e2 primeira aresta incidente a v
                    Aresta e2 = primeiraArestaIncidente(grafoCopia, v);

                    // Conecta as arestas
                    nextEdge.put(e1, e2);
                    prevEdge.put(e2, e1);

                    // Atualiza EulerEdge se necessário
                    if (EulerEdge.get(v) == null) {
                        EulerEdge.put(v, e2);
                    }

                    e1 = e2;
                    v = oposto(v, e1);

                    // Remove a aresta e1 do grafo
                    grafoCopia.removeA(e1);
                }

                // Fecha o subciclo
                prevEdge.put(e0, e1);
                nextEdge.put(e1, e0);

                // Atualiza EulerEdge se necessário
                if (EulerEdge.get(u) == null) {
                    EulerEdge.put(u, e0);
                } else {
                    // Insere novo subciclo no subciclo preexistente
                    Aresta e1_existente = EulerEdge.get(u);
                    Aresta e2_existente = prevEdge.get(e1_existente);
                    Aresta e3_novo = prevEdge.get(e0);

                    nextEdge.put(e2_existente, e0);
                    nextEdge.put(e3_novo, e1_existente);
                }
            }

            k++;
        }

        // Reconstruir o ciclo euleriano
        return reconstruirCiclo(s);
    }

    // Métodos auxiliares
    private GrafoNaoDirigido copiarGrafo(GrafoNaoDirigido original) {
        GrafoNaoDirigido copia = new GrafoNaoDirigido();

        // Copiar todas as arestas
        for (Aresta aresta : original.arestas()) {
            // Para evitar duplicatas em grafo não dirigido
            if (aresta.getOrigem().compareTo(aresta.getDestino()) <= 0) {
                copia.insereA(aresta.getOrigem(), aresta.getDestino());
            }
        }

        return copia;
    }

    private String encontrarVerticeInicial(GrafoNaoDirigido grafo) {
        for (String vertice : grafo.vertices()) {
            if (temArestasIncidentes(grafo, vertice)) {
                return vertice;
            }
        }
        return null;
    }

    private boolean temArestasIncidentes(GrafoNaoDirigido grafo, String vertice) {
        return grafo.adj(vertice).iterator().hasNext();
    }

    private Aresta primeiraArestaIncidente(GrafoNaoDirigido grafo, String vertice) {
        // Pega o primeiro vizinho e retorna a aresta correspondente
        for (String vizinho : grafo.adj(vertice)) {
            return grafo.getA(vertice, vizinho);
        }
        return null;
    }

    private String oposto(String vertice, Aresta aresta) {
        if (vertice.equals(aresta.getOrigem())) {
            return aresta.getDestino();
        } else {
            return aresta.getOrigem();
        }
    }

    private List<String> reconstruirCiclo(String inicio) {
        List<String> ciclo = new ArrayList<>();

        if (EulerEdge.get(inicio) == null) {
            return ciclo;
        }

        Aresta arestaAtual = EulerEdge.get(inicio);
        String verticeAtual = inicio;

        ciclo.add(verticeAtual);

        do {
            // Adiciona o próximo vértice
            verticeAtual = oposto(verticeAtual, arestaAtual);
            ciclo.add(verticeAtual);

            // Move para a próxima aresta
            arestaAtual = nextEdge.get(arestaAtual);

        } while (!verticeAtual.equals(inicio) || !arestaAtual.equals(EulerEdge.get(inicio)));

        return ciclo;
    }

    // Método para verificar se o grafo é euleriano
    public static boolean isEuleriano(GrafoNaoDirigido grafo) {
        // Verifica se todos os vértices têm grau par
        for (String vertice : grafo.vertices()) {
            int grau = 0;
            for (String vizinho : grafo.adj(vertice)) {
                grau++;
            }
            if (grau % 2 != 0) {
                return false;
            }
        }
        return true;
    }
}