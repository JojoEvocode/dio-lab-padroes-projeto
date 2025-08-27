package one.digitalinnovation.gof.singleton;

/**
 * Singleton "Lazy Holder".
 * 
 * @see <a href="https://stackoverflow.com/a/24018148">Referencia</a>
 * 
 * @author falvojr
 */
public class N3SingletonLazyHolder {

	// Classe interna (innerclass) privada e estática
	// essa classe é quem tem a instância, que agora deve ser pública
	// a única função dessa classe é ENCAPSULAR a instância
	private static class InstanceHolder {
		public static N3SingletonLazyHolder instancia = new N3SingletonLazyHolder();
	}

	private N3SingletonLazyHolder() {
		super();
	}

	// Agora para acessar a instância, é necessário chamar a classe Holder
	// ela tem característcas interessantes como thread safe (ver link)
	public static N3SingletonLazyHolder getInstancia() {
		return InstanceHolder.instancia;
	}
}
