package ar.edu.unlam.pb1.interfaz.enums;

public enum MenuPrincipal {

	REGISTRAR_BICICLETA("Registrar Bicicleta"), INICIAR_VIAJAR_EN_BICICLETA("Viajar en Bicicleta"),
	FINALIZAR_VIAJE_EN_BICICLETA("Finalizar viaje en Bicicleta"),
	MOSTRAR_BICICLETAS_ORDENADAS_ASCENDENTE_POR_NIVEL_BATERIA(
			"Mostrar bicicletas ordenadas en forma ascendente por Nivel de Bateria"),
	MOSTRAR_LAS_BICICLETAS_URBANAS_EN_VIAJE("Mostrar las bicicletas urbanas en viaje"),
	MOSTRAR_BICICLETA_CON_MENOR_NIVEL_DE_BATERIA("Mostrar la bicicleta con el menor nivel de bateria"), SALIR("Salir");

	String descripcion;

	MenuPrincipal(String descripcion) {
		this.descripcion = descripcion;
	}

	public String obtenerDescripcion() {
		return this.descripcion;
	}

	public static String obtenerMenuPrincipal() {
		MenuPrincipal[] opciones = MenuPrincipal.values();
		String menu = "\n---------- Menu Principal ----------------\n";
		for (int i = 0; i < opciones.length; i++) {
			menu += "\n" + (i + 1) + " " + opciones[i].obtenerDescripcion() + "\n";
		}
		return menu;
	}

}
