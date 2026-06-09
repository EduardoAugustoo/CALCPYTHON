import pytest

from calculadora import Calculadora


def test_soma():
    calc = Calculadora()
    assert calc.soma(5, 3) == 8


def test_subtracao():
    calc = Calculadora()
    assert calc.subtracao(5, 3) == 2


def test_multiplicacao():
    calc = Calculadora()
    assert calc.multiplicacao(5, 3) == 15


def test_divisao():
    calc = Calculadora()
    assert calc.divisao(10, 2) == 5


def test_divisao_por_zero():
    calc = Calculadora()
    with pytest.raises(ZeroDivisionError):
        calc.divisao(10, 0)
