package atividade02;

import atividade01.GrafoDirigido;
import atividade01.GrafoNaoDirigido;

public class MainAtividade02 {

    public static void main(String[] args) {
    	
    	// Teste 01 grafo dirigido busca em profundida
        GrafoDirigido g1 = new GrafoDirigido();
        g1.insereA("A", "B");
        g1.insereA("B", "C");
        g1.insereA("C", "D");
        
        AlgoritmosBFSeDFS agd1 = new AlgoritmosBFSeDFS(g1);
        agd1.DFS();
        	/*
        
        // Teste 02 grafo dirigido busca em largura
        GrafoDirigido g2 = new GrafoDirigido();
        g2.insereA("W", "X");
        g2.insereA("X", "Y");
        g2.insereA("Y", "Z");
        
        AlgoritmosBFSeDFS agd2 = new AlgoritmosBFSeDFS(g2);
        agd2.BFS("W");
        /*
        // Teste 03 grafo nao dirigido busca em profundida
        GrafoNaoDirigido gn1 = new GrafoNaoDirigido();
        gn1.insereA("F", "G");
        gn1.insereA("G", "H");
        gn1.insereA("H", "F");
        gn1.insereA("I", "H");
        
        AlgoritmosBFSeDFS agnd3 = new AlgoritmosBFSeDFS(gn1);
        agnd3.DFS();
        //Teste 04 grafo nao dirigido busca em largura       
        GrafoNaoDirigido gn2 = new GrafoNaoDirigido();
        gn2.insereA("M", "O");
        gn2.insereA("M", "P");
        gn2.insereA("M", "N");
        gn2.insereA("M", "R");
        
        AlgoritmosBFSeDFS agnd4 = new AlgoritmosBFSeDFS(gn2);
        agnd4.BFS("M");
       */
    }
}
