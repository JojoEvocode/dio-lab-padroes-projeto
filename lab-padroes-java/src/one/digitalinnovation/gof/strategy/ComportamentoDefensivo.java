package one.digitalinnovation.gof.strategy;

// Classe que implementa a interface para movimentação defensiva
public class ComportamentoDefensivo implements Comportamento {

	@Override
	public void mover() {
		System.out.println("Movendo-se defensivamente...");
	}

}
