package model.Services;

public class Real extends Moeda {
	
	public Real(double valorInicial) {
		this.valor = valorInicial;
	}

	@Override
	public void informacoes() {
		System.out.println("Real: " + valor);
		
	}

	@Override
	public double converter() {
		return this.valor;
	}
	
	@Override
	public boolean equals(Object objeto) {
		if (this.getClass() != objeto.getClass()) {
			return false;
		}
		
		Real objetoReal = (Real) objeto;
		
		if (this.valor != objetoReal.valor) {
			return false;
		}
		
		return true;
	}
	

}

