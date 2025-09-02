package model.Services;

import java.util.ArrayList;

public class Cofrinho {
	
	private ArrayList<Moeda> listaMoedas;
	
	public Cofrinho() {
		this.listaMoedas = new ArrayList<>();
	}
	
	public void adicionar(Moeda moeda) {
		this.listaMoedas.add(moeda);
	}
	
	public void remover(Moeda moeda) {
		this.listaMoedas.remove(moeda);
	}
	
	public void listarMoedas() {
		
		if (this.listaMoedas.isEmpty()) {
			System.out.println("");
			return;
		}
		
		for(Moeda moeda : this.listaMoedas) {
			moeda.informacoes();
		}
	}
	
	public double totalConvertido() {
		if(this.listaMoedas.isEmpty()) {
			return 0;
		}
		
		double valorAcumulado = 0;
		
		for (Moeda moeda : this.listaMoedas) {
			valorAcumulado = valorAcumulado + moeda.converter();
		}
		
		return valorAcumulado;

	}

}