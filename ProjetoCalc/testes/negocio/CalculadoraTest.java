package negocio;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class CalculadoraTest {
	@Test
	public void testSoma() {
		Calculadora calc = new Calculadora();
		int resultado = calc.soma(5, 3);
		assertEquals(8, resultado);
	}

	@Test
	public void testSubtracao() {
		Calculadora calc = new Calculadora();
		int resultado = calc.subtracao(5, 3);
		assertEquals(2, resultado);
	}

	@Test
	public void testMultiplicacao() {
		Calculadora calc = new Calculadora();
		int resultado = calc.multiplicacao(5, 3);
		assertEquals(15, resultado);
	}

	@Test
	public void testDivisao() {
		Calculadora calc = new Calculadora();
		double resultado = calc.divisao(10, 2);
		assertEquals(5.0, resultado, 0.0001);
	}

	@Test(expected = ArithmeticException.class)
	public void testDivisaoPorZero() {
		Calculadora calc = new Calculadora();
		calc.divisao(10, 0);
	}
}
