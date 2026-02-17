package calculadora.dominio;

public class Operacion {
	private String texto;
	private double resultado;

	/**
	 * Crea un nuevo registro de operación. *
	 * 
	 * @param texto     La expresión original introducida.
	 * @param resultado El valor numérico obtenido tras el cálculo.
	 */
	public Operacion(String texto, double resultado) {
		this.texto = texto;
		this.resultado = resultado;
	}

	/**
	 * Devuelve una representación textual de la operación y su resultado. *
	 * 
	 * @return Cadena con formato "expresión = resultado".
	 */

	@Override
	public String toString() {
		return texto + " = " + resultado;
	}
}
