package ar.edu.unlam.pb1.dominio.enums;

public enum TipoDeBicicleta {

	URBANA("Urbania"), 
	MONTANIA("Montania"), 
	PLEGABLE("Pregable"), 
	CARRETERA("Carretera"), 
	CARGA("Carga");

	private String descripcion;

	private TipoDeBicicleta(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public static String mostrarMenu() {

		String menu = "";
		TipoDeBicicleta[] opciones = TipoDeBicicleta.values();

		for (int i = 0; i < opciones.length; i++) {
			menu += (i + 1) + " - " + opciones[i].getDescripcion() + " \n ";
		}
		return menu;
	}

}
