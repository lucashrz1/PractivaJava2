package ar.edu.unlam.pb1.dominio;

import ar.edu.unlam.pb1.dominio.enums.TipoDeBicicleta;

public class Bicicleta {

	public static int contadorId = 1;
	private String idBici;
	private TipoDeBicicleta tipoDeBicicleta;
	private int nivelDeBateria;
	private double velocidadActual;
	private boolean disponibilidad;

	public Bicicleta(String idBici, TipoDeBicicleta tipoDeBicicleta) {
		this.idBici = idBici;
		this.tipoDeBicicleta = tipoDeBicicleta;
		this.velocidadActual = 0;
		this.disponibilidad = true;
		this.nivelDeBateria = cargarBateria();
		contadorId++;

	}

	private int cargarBateria() {
		return (int) (Math.random() * 100 + 1);
	}

	public String getIdBici() {
		return this.idBici;
	}

	public void setIdBici(String idBici) {
		this.idBici = idBici;
	}

	public TipoDeBicicleta getTipoDeBicicleta() {
		return this.tipoDeBicicleta;
	}

	public void setTipoDeBicicleta(TipoDeBicicleta tipoDeBicicleta) {
		this.tipoDeBicicleta = tipoDeBicicleta;
	}

	public int getNivelDeBateria() {
		return this.nivelDeBateria;
	}

	public void setNivelDeBateria(int nivelDeBateria) {
		this.nivelDeBateria = nivelDeBateria;
	}

	public double getVelocidadActual() {
		return this.velocidadActual;
	}

	public void setVelocidadActual(double velocidadActual) {
		this.velocidadActual = velocidadActual;
	}

	public boolean getDisponibilidad() {
		return this.disponibilidad;
	}

	public void setDisponibilidad(boolean disponibilidad) {
		this.disponibilidad = disponibilidad;
	}
	public String toString() {
		return "\nId de bici: " + this.idBici +  
				 "\nTipo de bicicleta: " + this.tipoDeBicicleta+
				 "\nNivel de bateria: " + this.nivelDeBateria +
				 "\nVelocidadActual: " + this.velocidadActual +
				 "\nDisponibilidad: " + this.disponibilidad;
	}

}
