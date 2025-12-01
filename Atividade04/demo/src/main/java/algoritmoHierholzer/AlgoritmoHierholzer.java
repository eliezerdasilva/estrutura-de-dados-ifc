package algoritmoHierholzer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import grafo.Aresta;
import grafo.GrafoNaoDirigido;

public class AlgoritmoHierholzer {

	// Estruturas auxiliares para o algoritmo
	private Map<String, Aresta> EulerEdge = new HashMap<>();
	private Map<Aresta, Aresta> nextEdge = new HashMap<>();
	private Map<Aresta, Aresta> prevEdge = new HashMap<>();

	public List<String> encontrarCicloEuleriano(GrafoNaoDirigido grafo) {

		EulerEdge.clear();
		nextEdge.clear();
		prevEdge.clear();

		GrafoNaoDirigido grafoCopia = copiarGrafo(grafo);

		String s = encontrarVerticeInicial(grafoCopia);
		if (s == null)
			return new ArrayList<>();

		List<String> V_visit = new ArrayList<>();
		V_visit.add(s);
		int nV_visit = 1;
		int k = 0;

		while (k < nV_visit) {
			String u = V_visit.get(k);

			while (temArestasIncidentes(grafoCopia, u)) {

				Aresta e0 = primeiraArestaIncidente(grafoCopia, u);
				String v = oposto(u, e0);

				grafoCopia.removeA(e0);
				Aresta e1 = e0;

				while (!v.equals(u)) {
					if (!V_visit.contains(v)) {
						nV_visit++;
						V_visit.add(v);
					}

					Aresta e2 = primeiraArestaIncidente(grafoCopia, v);

					nextEdge.put(e1, e2);
					prevEdge.put(e2, e1);

					if (EulerEdge.get(v) == null) {
						EulerEdge.put(v, e2);
					}

					e1 = e2;
					v = oposto(v, e1);

					grafoCopia.removeA(e1);
				}

				prevEdge.put(e0, e1);
				nextEdge.put(e1, e0);

				if (EulerEdge.get(u) == null) {
					EulerEdge.put(u, e0);
				} else {

					Aresta e1_existente = EulerEdge.get(u);
					Aresta e2_existente = prevEdge.get(e1_existente);
					Aresta e3_novo = prevEdge.get(e0);

					nextEdge.put(e2_existente, e0);
					nextEdge.put(e3_novo, e1_existente);
				}
			}

			k++;
		}

		return reconstruirCiclo(s);
	}

	private GrafoNaoDirigido copiarGrafo(GrafoNaoDirigido original) {
		GrafoNaoDirigido copia = new GrafoNaoDirigido();

		for (Aresta aresta : original.arestas()) {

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

			verticeAtual = oposto(verticeAtual, arestaAtual);
			ciclo.add(verticeAtual);

			arestaAtual = nextEdge.get(arestaAtual);

		} while (!verticeAtual.equals(inicio) || !arestaAtual.equals(EulerEdge.get(inicio)));

		return ciclo;
	}

	public static boolean isEuleriano(GrafoNaoDirigido grafo) {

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