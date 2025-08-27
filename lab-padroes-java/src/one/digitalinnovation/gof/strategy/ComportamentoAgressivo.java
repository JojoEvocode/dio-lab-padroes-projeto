package one.digitalinnovation.gof.strategy;

// Classe que implementa a interface para movimentação agressiva
public class ComportamentoAgressivo implements Comportamento {

	@Override
	public void mover() {
		System.out.println("Movendo-se agressivamente...");
	}

}
