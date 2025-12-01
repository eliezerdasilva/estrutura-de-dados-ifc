package conjuntosDisjuntos;

import java.util.List;
import java.util.Map;

import grafo.GrafoNaoDirigido;
import unionFind.UnionFind;

public class ConjuntosDisjuntos {
    public boolean isConexo = false;
    public int numComponentes = 0;
    public Map<String, List<String>> componentes = null;

    public ConjuntosDisjuntos(boolean isConexo, int numComponentes,
            Map<String, List<String>> componentes) {
        this.isConexo = isConexo;
        this.numComponentes = numComponentes;
        this.componentes = componentes;
    }

    public static ConjuntosDisjuntos encontrarComponentes(GrafoNaoDirigido grafo) {
        UnionFind uf = new UnionFind();

        // MAKE-SET para todos os vértices
        for (String vertice : grafo.vertices()) {
            uf.makeSet(vertice);
        }

        // UNION para todas as arestas
        for (String vertice : grafo.vertices()) {
            for (String vizinho : grafo.adj(vertice)) {
                uf.union(vertice, vizinho);
            }
        }

        // Coletar resultados
        Map<String, List<String>> componentes = uf.getComponents();
        int numComponentes = uf.getRepresentatives().size();
        boolean isConexo = (numComponentes == 1);
        return new ConjuntosDisjuntos(isConexo, numComponentes, componentes);
    }
}