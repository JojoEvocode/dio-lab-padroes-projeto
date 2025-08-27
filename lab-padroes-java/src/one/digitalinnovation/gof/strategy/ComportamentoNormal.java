package one.digitalinnovation.gof.strategy;

// Classe que implementa a interface para movimentação normal
public class ComportamentoNormal implements Comportamento {

	@Override
	public void mover() {
		System.out.println("Movendo-se normalmente...");
	}

}
