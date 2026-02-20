package controller;

public class SomaSemOperacao {
	public SomaSemOperacao() {
		super();
	}
	public double somaValores(double n1, double n2) {
		// condição de parada, quando n2 chega a zero a recursão termina
		if(n2 == 0) {
			return n1;
		}
        // A cada chamada, incrementa-se o valor de 'n1' e decrementa o valor de 'n2'
		else {
			return somaValores(++n1, --n2);
		}
	}
}
