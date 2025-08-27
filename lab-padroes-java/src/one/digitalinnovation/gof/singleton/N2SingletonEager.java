package one.digitalinnovation.gof.singleton;

/**
 * Singleton "apressado".
 * 
 * @author falvojr
 */
public class N2SingletonEager {

	// Ao criar o atributo estático, a variável "instancia" já é instanciado
	// como um objeto do tipo "N2SingletonEager"
	private static N2SingletonEager instancia = new N2SingletonEager();

	private N2SingletonEager() {
		super();
	}

	// Ao utilizar a classe, a instância já é criada, e o método get
	// já chama a instância diretamente sem precisar de verificação
	public static N2SingletonEager getInstancia() {
		return instancia;
	}
}
