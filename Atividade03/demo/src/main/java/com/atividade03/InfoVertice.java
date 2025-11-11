package com.atividade03;

public class InfoVertice {
    enum Cor {
        BRANCO, CINZA, PRETO
    }

    Cor cor = Cor.BRANCO;
    int distancia = Integer.MAX_VALUE; // infinito no BFS
    String predecessor = null;
    int tempoDescoberta = 0; // DFS
    int tempoFinalizacao = 0; // DFS

    @Override
    public String toString() {
        return " InfoVertice  cor=" + cor + ", distancia=" + distancia + ", predecessor=" + predecessor
                + ", tempoDescoberta=" + tempoDescoberta + ", tempoFinalizacao=" + tempoFinalizacao + " \n ";
    }

}
