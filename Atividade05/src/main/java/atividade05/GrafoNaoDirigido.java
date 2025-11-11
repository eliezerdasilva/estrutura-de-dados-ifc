	package atividade05;



	public class GrafoNaoDirigido extends GrafoDirigido {
	    @Override
	    public void insereA(String u, String v) {
	        super.insereA(u, v);
	        super.insereA(v, u);
	    }

	    @Override
	    public void insereA(String u, String v, double peso) {
	        super.insereA(u, v, peso);
	        super.insereA(v, u, peso);
	    }

	    @Override
	    public void removeA(Aresta e) {
	        super.removeA(e);
	        super.removeA(new Aresta(e.getDestino(), e.getOrigem(), e.getPeso()));
	    }
	}