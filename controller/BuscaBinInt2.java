package controller;

import lib.gjgeres.ArvoreInt.ArvoreInt;

public class BuscaBinInt2 {

	public BuscaBinInt2() {
		// TODO Auto-generated constructor stub
	}
	
	ArvoreInt arvore = new ArvoreInt();
	
	public void InserirDados(int [] vetor) {
		for(int i : vetor) {
			arvore.insert(i);
		}	
	}
	
	public void RemoverDados(int i) {
		try {
			arvore.remove(i);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void MostrarDados() {
		try {
			arvore.prefixSearch();
			System.out.println(" ");
			System.out.println("===================================================================================");
			System.out.println(" ");
			arvore.infixSearch();
			System.out.println(" ");
			System.out.println("===================================================================================");
			System.out.println(" ");
			arvore.postfixSearch();
			System.out.println(" ");
			System.out.println("===================================================================================");
			System.out.println(" ");
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
}
