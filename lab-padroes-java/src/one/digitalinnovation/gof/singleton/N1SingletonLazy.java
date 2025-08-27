package one.digitalinnovation.gof.singleton;

/**
 * Singleton "preguiçoso".
 * 
 * @author falvojr
 */
public class N1SingletonLazy {

	// Um atributo privado e estático da classe é declarado como tipo
	// SingletonLazy e chamado de "instancia"
	private static N1SingletonLazy instancia;

	// O construtor da classe é configurado como privado, e IMPEDE que
	// outras classes instanciem objetos de SingletonLazy
	private N1SingletonLazy() {
		super();
	}

	// método público e estático retorna uma instância de SingletonLazy
	// o método verifica se a variável "instancia" já tem um objeto da
	// classe atribuído à ela, e caso não tenha, o objeto é instanciado
	// na hora e atribuído à variável, por fim, esse objeto é retornado
	public static N1SingletonLazy getInstancia() {
		if (instancia == null) {
			instancia = new N1SingletonLazy();
		}
		return instancia;
	}
}
