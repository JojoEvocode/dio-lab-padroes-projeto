package one.digitalinnovation.gof.strategy;

// CONTEXTO: A classe robô é o contexto 
public class Robo {

	// Atributo que define o comportamento dele é da Interface Comportamento
	private Comportamento comportamento;

	// Método set para mudar o tipo de comportamento
	public void setComportamento(Comportamento comportamento) {
		this.comportamento = comportamento;
	}

	// Método de movimentação, que define como será o movimento do robô
	// ele delega a responsabilidade à Strategy
	public void mover() {
		comportamento.mover();
	}
}
