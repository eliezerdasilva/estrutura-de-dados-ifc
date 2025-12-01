package teste;

import java.util.List;
import java.util.Map;

import Dijkstra.Dijkstra;
import FloydWarshall.FloydWarshall;
import grafo.GrafoDirigido;
import grafo.GrafoNaoDirigido;

public class Main {

	public static void main(String[] args) {
		
        	System.out.println("--------------------------- Dijkstra ----------------------------");
	        GrafoDirigido grafo01 = new GrafoDirigido();
	        
	        
	        grafo01.insereA("A", "B", 4.0);
	        grafo01.insereA("A", "C", 2.0);
	        grafo01.insereA("B", "C", 1.0);
	        grafo01.insereA("B", "D", 5.0);
	        grafo01.insereA("C", "D", 8.0);
	        grafo01.insereA("C", "E", 10.0);
	        grafo01.insereA("D", "E", 2.0);
	        grafo01.insereA("H", "J",5);

	        Map<String, Object> resultado = Dijkstra.dijkstra(grafo01, "A");
	        Dijkstra.imprimirResultados(resultado, "A");
	        
	        System.out.println("--------------------------- Floyd Warshall ----------------------------");
	        GrafoNaoDirigido grafo02 = new GrafoNaoDirigido();
	        
	        // Insere arestas com pesos (automaticamente bidirecionais)
	        grafo02.insereA("A", "B", 2.0);
	        grafo02.insereA("A", "C", 4.0);
	        grafo02.insereA("B", "C", 1.0);
	        grafo02.insereA("B", "D", 7.0);
	        grafo02.insereA("C", "D", 3.0);
	        
	        // Executa Floyd-Warshall (funciona igual para grafos não dirigidos)
	        Map<String, Object> resultadoFloyd = FloydWarshall.floydWarshall(grafo02);
	        
	        @SuppressWarnings("unchecked")
	        List<String> vertices = (List<String>) resultadoFloyd.get("vertices");
	        
	        System.out.println("GRAFO NÃO DIRIGIDO - FLOYD-WARSHALL");
	        FloydWarshall.imprimirMatrizDistancias(
	            (double[][]) resultadoFloyd.get("distancias"), vertices);
	        
	        FloydWarshall.imprimirTodosCaminhos(resultadoFloyd);
	        
	        System.out.println("--------------------------- Mesmo Grafo ----------------------------");
	        System.out.println("---------------------------- Dijkstra ------------------------------");
	        
	        Map<String, Object> resultado03 = Dijkstra.dijkstra(grafo01, "A");
	        Dijkstra.imprimirResultados(resultado03, "A");
	        System.out.println("--------------------------- Floyd Warshall ----------------------------");
	        
	        Map<String, Object> resultado04 = FloydWarshall.floydWarshall(grafo01);
	        
	        @SuppressWarnings("unchecked")
	        List<String> vertices04 = (List<String>) resultado04.get("vertices");
	        
	        System.out.println("GRAFO NÃO DIRIGIDO - FLOYD-WARSHALL");
	        FloydWarshall.imprimirMatrizDistancias(
	            (double[][]) resultado04.get("distancias"), vertices04);
	        
	        FloydWarshall.imprimirTodosCaminhos(resultado04);
	        
	        
	        
	        
	        
	        
	        
	        

	}

}
