package ar.edu.unlam.pb1.dominio;

import java.util.Iterator;

import ar.edu.unlam.pb1.dominio.enums.TipoDeBicicleta;

public class GestionDeViajeEnBicicleta {

	private static final int CANTIDAD_BICICLETAS = 200;
	private Bicicleta[] bicicletas;

	public GestionDeViajeEnBicicleta() {
		this.bicicletas = new Bicicleta[CANTIDAD_BICICLETAS];
	}

	public String generarIdBici() {
		String id = "ECO-2026-";

		int x = Bicicleta.contadorId;
		id += x;
		return id;

	}

	// REGISTRAR / AGREGAR
	// Analogía: "encontrar un asiento vacío en el cine"
	public boolean registrarBicicleta(String idBici, TipoDeBicicleta tipo) {

		for (int i = 0; i < this.bicicletas.length; i++) {

			if (this.bicicletas[i] == null) { // Encontraste el hueco
				this.bicicletas[i] = new Bicicleta(idBici, tipo); // Ocupalo

				return true; // Éxito
			}
		}
		return false; // No hay huecos
	}

	public boolean iniciarViaje(String idBici, double velocidadActual) {
		// PASO 1: Recorrer TODO el array de bicicletas
		for (int i = 0; i < this.bicicletas.length; i++) {

			// PASO 2: Verificar que la posición NO sea null
			if (this.bicicletas[i] != null) {
				// PASO 3: Buscar la bicicleta con ese ID
				if (this.bicicletas[i].getIdBici().equals(idBici)) {

					if (this.bicicletas[i].getDisponibilidad() && velocidadActual >= 1.0 && velocidadActual <= 45.0
							&& this.bicicletas[i].getNivelDeBateria() >= 15) {

						// PASO 5: Si TODAS son TRUE, actualizar
						this.bicicletas[i].setDisponibilidad(false); // Ya NO está disponible
						this.bicicletas[i].setVelocidadActual(velocidadActual); // Asignar velocidad

						return true;
					}
				}
			}
		}

		return false;
	}

	public boolean finalizarViaje(String idBici) {

		for (int i = 0; i < this.bicicletas.length; i++) {
			if (this.bicicletas[i] != null && this.bicicletas[i].getIdBici().equals(idBici)) {

				double bateriaActual = this.bicicletas[i].getNivelDeBateria();
				double descuento = bateriaActual * 0.15;
				double bateriaNueva = bateriaActual - descuento;

				if (bateriaNueva < 0) {
					bateriaNueva = 0;
				}
				this.bicicletas[i].setNivelDeBateria((int) bateriaNueva);
				this.bicicletas[i].setDisponibilidad(true);
				this.bicicletas[i].setVelocidadActual(0);
				return true;
			}

		}
		return false;
	}

	public String mostrarTodasLasBicis() {
		String mostrar = "";

		for (int i = 0; i < bicicletas.length; i++) {
			if (this.bicicletas[i] != null) {
				mostrar += " - " + this.bicicletas[i].toString() + "\n";
			}
		}
		return mostrar;
	}

	public Bicicleta obtenerBicicletaConMenorNivelDeBateria() {
		int minBateria = 101;
		Bicicleta bicicletaMenor = null;
		// PASO 1: Recorrer TODAS las bicicletas
		for (int i = 0; i < this.bicicletas.length; i++) {

			// PASO 2: Si la bicicleta existe y tiene MENOS batería que el récord
			if (this.bicicletas[i] != null && this.bicicletas[i].getNivelDeBateria() < minBateria) {

				// PASO 3: Actualizar el récord
				minBateria = this.bicicletas[i].getNivelDeBateria();
				bicicletaMenor = this.bicicletas[i];
			}
		}
		return bicicletaMenor;
	}

	public Bicicleta[] obtenerBicicletasUrbanasEnViaje() {
		int cantidad = 0;

		// PASO 1: Contar cuántas bicicletas son URBANAS y están EN VIAJE
		for (int i = 0; i < this.bicicletas.length; i++) {
			if (this.bicicletas[i] != null && this.bicicletas[i].getTipoDeBicicleta() == TipoDeBicicleta.URBANA
					&& !this.bicicletas[i].getDisponibilidad()) {
				cantidad++;
			}
		}
		// PASO 2: Crear array con ese tamaño
		Bicicleta[] resultado = new Bicicleta[cantidad];
		int posicion = 0;

		// PASO 3: Llenar el array SOLO con las que cumplen
		for (int i = 0; i < this.bicicletas.length; i++) {
			if (this.bicicletas[i] != null && this.bicicletas[i].getTipoDeBicicleta() == TipoDeBicicleta.URBANA
					&& !this.bicicletas[i].getDisponibilidad()) {
				resultado[posicion] = this.bicicletas[i];
				posicion++;
			}
		}
		return resultado;

	}

	public Bicicleta[] ordenarAscententeBicicletasPorNivelDeBateria() {
		Bicicleta auxiliar = null;

		for (int i = 0; i < this.bicicletas.length; i++) {
			for (int j = 0; j < this.bicicletas.length - 1; j++) {
				if (this.bicicletas[j] != null && this.bicicletas[j + 1] != null
						&& this.bicicletas[j].getNivelDeBateria() > this.bicicletas[j + 1].getNivelDeBateria()) {

					auxiliar = this.bicicletas[j + 1];
					this.bicicletas[j + 1] = this.bicicletas[j];
					this.bicicletas[j] = auxiliar;

				}
			}
		}
		return this.bicicletas;

	}

}
