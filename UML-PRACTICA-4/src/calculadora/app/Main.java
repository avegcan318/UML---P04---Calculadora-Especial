package calculadora.app;

import java.util.List;

import calculadora.dominio.Operacion;
import calculadora.dominio.ResultadoAnalisis;

public class Main {
	public static void main(String[] args) {
		Consola consola = new Consola();
		Analizador analizador = new Analizador();
		GestorCalculadora calc = new GestorCalculadora();
		boolean activo = true;

		consola.escribirLinea("CALCULADORA\n-----------------");

		while (activo) {
			String entrada = consola.leerTexto("> ");
			ResultadoAnalisis res = analizador.analizar(entrada, calc.getUltimoResultado());

			if (entrada.isEmpty()) {
				continue;
			}

			switch (res.comando()) {
			case QUIT -> {
				activo = false;
				consola.escribirLinea("Se ha salido de la Calculadora.");
			}
			case RESET -> {
				calc.reset();
				consola.escribirLinea("Reset completado.");
			}
			case LIST -> mostrarHistorial(calc, consola);
			case RESULT -> consola.escribirLinea(String.valueOf(calc.getUltimoResultado()));
			case CALCULO -> {
				try {
					double resultado = calc.calcular(res, entrada);
					consola.escribirLinea(String.valueOf(resultado));
				} catch (Exception e) {
					consola.escribirLinea("ERROR: " + e.getMessage());
				}
			}
			case ERROR -> consola.escribirLinea("ERROR: " + res.mensajeError());
			}
		}
		consola.cerrar();
	}

	private static void mostrarHistorial(GestorCalculadora c, Consola con) {
		List<Operacion> h = c.getHistorial();
		if (h.isEmpty()) {
			con.escribirLinea("Historial vacío.");
		} else {
			for (int i = 0; i < h.size(); i++) {
				con.escribirLinea((i + 1) + ". " + h.get(i));
			}
			con.escribirLinea("Último resultado: " + c.getUltimoResultado());
		}
	}
}
