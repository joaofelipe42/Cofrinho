package model.Services;

import java.util.Scanner;

import model.util.Menus;

public class ServicosDoCofrinho {
	
	Scanner sc = new Scanner(System.in);
	Cofrinho cofrinho = new Cofrinho();
	
	public void programa() {

		Menus.menuPrincipal();
		int opcao = sc.nextInt();

		switch(opcao){
		
			case 5:
				System.out.println("Programa encerrado!");
				break;
			case 1:
				Menus.menuDasMoedas();
			
				int moedaEscolhida = sc.nextInt();
				System.out.println("Escolha um valor: ");
			
				double valorMoeda = sc.nextDouble();
			
				if (moedaEscolhida == 1) {
					Real moeda = new Real(valorMoeda);
					cofrinho.adicionar(moeda);
				
				} else if(moedaEscolhida == 2) {
					cofrinho.adicionar(new Dolar(valorMoeda));
				
				}else if(moedaEscolhida == 3) {
					cofrinho.adicionar(new Euro(valorMoeda));
				
				}
			
				programa();
				break;
			case 2:
			
				Menus.menuDasMoedas();
			
				int moedaSelecionada = sc.nextInt();
				System.out.println("Escolha um valor: ");
				System.out.println();
			
				double valorDaMoeda = sc.nextDouble();
			
				if (moedaSelecionada == 1) {
					cofrinho.remover(new Real(valorDaMoeda));
				
				} else if(moedaSelecionada == 2) {
					cofrinho.remover(new Dolar(valorDaMoeda));
				
				}else if(moedaSelecionada == 3) {
					cofrinho.remover(new Euro(valorDaMoeda));
				
				}
			
				programa();
				break;
			
			case 3:
				cofrinho.listarMoedas();
				programa();
				break;
			
			case 4:
				double valorTotalAcumulado = cofrinho.totalConvertido();
				System.out.println("Valor coinvertido" + valorTotalAcumulado);
				programa();
				break;
			
			default:
				System.out.println("Você escolheu uma opção invalida, \nFavor digitar uma opção válida \n");
				programa();
			}

		sc.close();
	}
	
}
