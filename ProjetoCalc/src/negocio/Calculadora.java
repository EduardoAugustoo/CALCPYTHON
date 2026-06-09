package negocio;

public class Calculadora {
	public int soma(int a, int b) {
		return a + b;
	}

	public int subtracao(int a, int b) {
		return a - b;
	}

	public int multiplicacao(int a, int b) {
		return a * b;
	}

	public double divisao(int a, int b) {
		if (b == 0) {
			throw new ArithmeticException("Nao e possivel dividir por zero");
		}

		return (double) a / b;
	}

	public static void main(String[] args) {
		Calculadora calc = new Calculadora();
		int resultado = calc.soma(2, 3);
		System.out.println("Resultado: " + resultado);
	}
}
