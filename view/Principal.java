package view;

import controller.BuscaBinInt2;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] vet = {7, 8, 3, 4, 2, 1, 6, 5};
		
		BuscaBinInt2 busca = new BuscaBinInt2();	
		for(var i: vet) {
			busca.InserirDados(vet);
		}
		
		busca.MostrarDados();
		
		busca.RemoverDados(7);
		busca.RemoverDados(6);
		
		busca.MostrarDados();
	}

}
