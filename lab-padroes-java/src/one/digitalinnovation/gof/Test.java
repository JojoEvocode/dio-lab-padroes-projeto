package one.digitalinnovation.gof;

import one.digitalinnovation.gof.facade.Facade;

import one.digitalinnovation.gof.singleton.N2SingletonEager;
import one.digitalinnovation.gof.singleton.N1SingletonLazy;
import one.digitalinnovation.gof.singleton.N3SingletonLazyHolder;

import one.digitalinnovation.gof.strategy.Comportamento;
import one.digitalinnovation.gof.strategy.ComportamentoAgressivo;
import one.digitalinnovation.gof.strategy.ComportamentoDefensivo;
import one.digitalinnovation.gof.strategy.ComportamentoNormal;
import one.digitalinnovation.gof.strategy.Robo;

public class Test {

	public static void main(String[] args) {

		// Singleton
		// Em todos os casos (Lazy, Eager e LazyHolder), a reatribuição da variável
		// com uma instância deve retonar o mesmo endereço de memória, visto que
		// trata-se da mesma instância em todos os casos

		N1SingletonLazy lazy = N1SingletonLazy.getInstancia();
		System.out.println(lazy);
		lazy = N1SingletonLazy.getInstancia();
		System.out.println(lazy);

		N2SingletonEager eager = N2SingletonEager.getInstancia();
		System.out.println(eager);
		eager = N2SingletonEager.getInstancia();
		System.out.println(eager);

		N3SingletonLazyHolder lazyHolder = N3SingletonLazyHolder.getInstancia();
		System.out.println(lazyHolder);
		lazyHolder = N3SingletonLazyHolder.getInstancia();
		System.out.println(lazyHolder);

		// Strategy

		// Instanciação dos objetos a partir da interface Comportamento (polimorfismo)
		Comportamento defensivo = new ComportamentoDefensivo();
		Comportamento normal = new ComportamentoNormal();
		Comportamento agressivo = new ComportamentoAgressivo();

		// Instanciação do objeto robô (Contexto)
		Robo robo = new Robo();

		// Objeto Robô tem seu atributo Comportamento configurado
		// como ComportamentoNormal
		robo.setComportamento(normal);

		// O objeto chama o método mover, que passa o método
		// para o atributo Comportamento, como este está configurado
		// como "Normal" a implementação de Mover em ComportamentoNormal
		// será executada
		robo.mover();
		robo.mover();

		// Mesma coisa com comportamento defensivo
		robo.setComportamento(defensivo);
		robo.mover();

		// Mesma coisa com comportamento agressivo
		robo.setComportamento(agressivo);
		robo.mover();
		robo.mover();
		robo.mover();

		// Facade

		Facade facade = new Facade();
		facade.migrarCliente("Venilton", "14801788");
	}

}
