package calculadora.app;

import java.util.ArrayList;
import java.util.List;

import calculadora.dominio.Operacion;
import calculadora.dominio.ResultadoAnalisis;
import calculadora.dominio.TipoOperador;

public class GestorCalculadora {

	private double ultimoResultado;
	private final List<Operacion> historial;

	public GestorCalculadora() {
		this.ultimoResultado = 0;
		this.historial = new ArrayList<>();
	}

	/**
	 * Realiza un cálculo de izquierda a derecha sin prioridad de operadores.
	 * 
	 * @param analisis Datos extraídos por el analizador.
	 * @param entrada  Texto original para el historial.
	 * @return El resultado del cálculo.
	 * @throws ArithmeticException Si hay una división por cero.
	 */
	public double calcular(ResultadoAnalisis analisis, String entrada) {
		List<Double> nums = analisis.numeros();
		List<TipoOperador> ops = analisis.operadores();
		double res = nums.get(0);

		for (int i = 0; i < ops.size(); i++) {
			double siguiente = nums.get(i + 1);
			switch (ops.get(i)) {
			case SUMA -> res += siguiente;
			case RESTA -> res -= siguiente;
			case MULTIPLICACION -> res *= siguiente;
			case DIVISION -> {
				if (siguiente == 0)
					throw new ArithmeticException("División por cero.");
				res /= siguiente;
			}
			}
		}
		this.ultimoResultado = res;
		this.historial.add(new Operacion(entrada, res));
		return res;
	}

	public void reset() {
		this.ultimoResultado = 0;
		this.historial.clear();
	}

	public double getUltimoResultado() {
		return ultimoResultado;
	}

	public List<Operacion> getHistorial() {
		return new ArrayList<>(historial);
	}

}
