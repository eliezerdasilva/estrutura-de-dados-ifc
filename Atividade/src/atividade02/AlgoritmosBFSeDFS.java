package atividade02;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

import atividade01.GrafoDirigido;

class AlgoritmosBFSeDFS {
	
    private GrafoDirigido grafo;
    public Map<String, InfoVertice> info;
    private int tempo; // usado no DFS

    public AlgoritmosBFSeDFS(GrafoDirigido grafo) {
        this.grafo = grafo;
        this.info = new HashMap<>();
        for (String v : grafo.vertices()) {
            info.put(v, new InfoVertice());
        }
    }

    // ---------- BFS ---------- 
    //Entedido
    public void BFS(String origem) {
        for (String v : grafo.vertices()) {
            InfoVertice iv = info.get(v);
            iv.cor = InfoVertice.Cor.BRANCO;
            iv.distancia = Integer.MAX_VALUE;
            iv.predecessor = null;
        }
        //Isso nao é uma referencia de outro objeto mas sim uma copia
        InfoVertice s = info.get(origem);
        s.cor = InfoVertice.Cor.CINZA;
        s.distancia = 0;

        Queue<String> fila = new LinkedList<>();
        
        fila.add(origem);

        while (!fila.isEmpty()) {
            String u = fila.poll();
            
            for (String v : grafo.adj(u)) {
                InfoVertice iv = info.get(v);
                if (iv.cor == InfoVertice.Cor.BRANCO) {
                    iv.cor = InfoVertice.Cor.CINZA;
                    iv.distancia = info.get(u).distancia + 1;
                    iv.predecessor = u;
                    //Ele adiciona aqui o proximo vertice a ser comparado
                    fila.add(v);
                }
            }
            info.get(u).cor = InfoVertice.Cor.PRETO;
        }

        imprimirTabela("BFS", origem);
    }

    // ---------- DFS ----------
    public void DFS() {
    	
        for (String v : grafo.vertices()) {
            InfoVertice iv = info.get(v);
            iv.cor = InfoVertice.Cor.BRANCO;
            iv.predecessor = null;
        }
        tempo = 0;
        for (String v : grafo.vertices()) {
            if (info.get(v).cor == InfoVertice.Cor.BRANCO) {
                DFS_Visit(v);
            }
        }
        imprimirTabela("DFS", null);
    }

    private void DFS_Visit(String u) {
        tempo++;
        InfoVertice iu = info.get(u);
        iu.tempoDescoberta = tempo;
        iu.cor = InfoVertice.Cor.CINZA;

        for (String v : grafo.adj(u)) {
            InfoVertice iv = info.get(v);
            if (iv.cor == InfoVertice.Cor.BRANCO) {
            	System.out.println(iv);
                iv.predecessor = u;
                DFS_Visit(v);
            }
        }
  
        iu.cor = InfoVertice.Cor.PRETO; 
        tempo++;
        iu.tempoFinalizacao = tempo;
    }

    // ---------- Impressão da Tabela ----------
    private void imprimirTabela(String metodo, String origem) {
        System.out.println("\n=== Resultado " + metodo + (origem != null ? " (origem: " + origem + ")" : "") + " ===");
        System.out.printf("| %-5s | %-9s | %-11s | %-10s | %-10s |\n",
                "Vert", "Distância", "Predecessor", "Descoberta", "Finalização");
        System.out.println("---------------------------------------------------------------");
        for (String v : grafo.vertices()) {
            InfoVertice iv = info.get(v);
            String dist = (iv.distancia == Integer.MAX_VALUE ? "∞" : String.valueOf(iv.distancia));
            System.out.printf("| %-5s | %-9s | %-11s | %-10d | %-10d |\n",
                    v, dist, (iv.predecessor == null ? "-" : iv.predecessor),
                    iv.tempoDescoberta, iv.tempoFinalizacao);
        }
    }
}