package atividade05;

import java.util.Objects;

public class Aresta {
    private String origem;
    private String destino;
    private double peso;

    public Aresta(String origem, String destino) {
        this(origem, destino, 1.0); // Peso padrão 1.0
    }

    public Aresta(String origem, String destino, double peso) {
        this.origem = origem;
        this.destino = destino;
        this.peso = peso;
    }

    public String getOrigem() {
        return origem;
    }

    public String getDestino() {
        return destino;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    @Override
    public String toString() {
        return "(" + origem + " -> " + destino + ", peso: " + peso + ")";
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