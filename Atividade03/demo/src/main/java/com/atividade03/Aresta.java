package com.atividade03;

import java.util.Objects;

public class Aresta {
    private String origem;
    private String destino;

    public Aresta(String origem, String destino) {
        this.origem = origem;
        this.destino = destino;
    }

    public String getOrigem() {
        return origem;
    }

    public String getDestino() {
        return destino;
    }

    @Override
    public String toString() {
        return "(" + origem + " -> " + destino + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Aresta))
            return false;
        Aresta e = (Aresta) o;
        return Objects.equals(origem, e.origem) && Objects.equals(destino, e.destino);
    }

    @Override
    public int hashCode() {
        return Objects.hash(origem, destino);
    }
}
