package ar.edu.unlam.pb1.interfaz;

import java.util.Scanner;

import ar.edu.unlam.pb1.dominio.Bicicleta;
import ar.edu.unlam.pb1.dominio.GestionDeViajeEnBicicleta;
import ar.edu.unlam.pb1.dominio.enums.TipoDeBicicleta;
import ar.edu.unlam.pb1.interfaz.enums.MenuPrincipal;

public class InterfazViajeEnBicicleta {

	private static Scanner teclado = new Scanner(System.in);

	public static void main(String[] args) {

		GestionDeViajeEnBicicleta administracionBici = new GestionDeViajeEnBicicleta();
		MenuPrincipal[] opciones = MenuPrincipal.values();
		MenuPrincipal opcionSeleccionada = MenuPrincipal.REGISTRAR_BICICLETA;

		do {
			System.out.println(MenuPrincipal.obtenerMenuPrincipal());
			System.out.println("Seleccione una opcion: ");
			int numeroIngresado = teclado.nextInt();
			opcionSeleccionada = opciones[numeroIngresado - 1];

			switch (opcionSeleccionada) {
			case REGISTRAR_BICICLETA:
				registrarBicicleta(administracionBici);
				break;
			case INICIAR_VIAJAR_EN_BICICLETA:
				iniciarViajeEnBicicleta(administracionBici);
				break;
			case FINALIZAR_VIAJE_EN_BICICLETA:
				finalizarViajeEnBicicleta(administracionBici);
				break;
			case MOSTRAR_BICICLETAS_ORDENADAS_ASCENDENTE_POR_NIVEL_BATERIA:
				mostrarBicicletasOrdenadasAscendentePorNivelDeBateria(administracionBici);
				break;
			case MOSTRAR_LAS_BICICLETAS_URBANAS_EN_VIAJE:
				mostrarLasBicicletasUrbanasQueSeEncuentranEnViaje(administracionBici);
				break;
			case MOSTRAR_BICICLETA_CON_MENOR_NIVEL_DE_BATERIA:
				mostrarLaBicicletaConMenorNivelDeBateria(administracionBici);
				break;
			case SALIR:
				mostrarPorPantalla("Gracias por utlizar el sistema de viajes en bicicleta.");
				break;
			}

		} while (opcionSeleccionada != MenuPrincipal.SALIR);

	}

	
	private static void registrarBicicleta(GestionDeViajeEnBicicleta administacionBici) {
		// 1. Generar ID único
		String idBici = administacionBici.generarIdBici();

		// 2. Pedir tipo de bicicleta
		TipoDeBicicleta tipoBici = ingresarTipoDeBicicleta("Elige el tipo de bicicleta:");

		// 3. Llamar al método del gestor
		boolean seRegistro = administacionBici.registrarBicicleta(idBici, tipoBici);

		// 4. Mostrar resultado
		if (seRegistro) {
			System.out.println(" Registro exitoso. ID: " + idBici);
		} else {
			System.out.println(" Error en el registro. No hay espacio.");
		
	}
	}


	private static void iniciarViajeEnBicicleta(GestionDeViajeEnBicicleta administracionBici) {
	    String idBici = ingresarString("Ingrese ID de la bicicleta:");
	    double velocidad = 0;
	    boolean velocidadValida = false;
	    while (!velocidadValida) {
	        System.out.println("Ingrese velocidad (1.0 - 45.0):");
	        velocidad = teclado.nextDouble();
	        if (velocidad >= 1.0 && velocidad <= 45.0) {
	            velocidadValida = true;
	        } else {
	            System.out.println(" Error. Velocidad debe estar entre 1.0 y 45.0. Intente nuevamente:");
	        }
	    }
	    
	   
	    boolean seInicio = administracionBici.iniciarViaje(idBici, velocidad);
	    
	    if (seInicio) {
	        System.out.println("✅ Viaje iniciado correctamente.");
	    } else {
	        System.out.println("❌ Error al iniciar viaje. Verifique disponibilidad y batería.");
	    }
	}


	private static void finalizarViajeEnBicicleta(GestionDeViajeEnBicicleta administracionBici) {
		// 1. Pedir ID de la bicicleta
		String idBici = ingresarString("Ingrese ID de la bicicleta a finalizar:");
		
		// 2. Llamar al método del gestor
		boolean seFinalizó = administracionBici.finalizarViaje(idBici);
		
		// 3. Mostrar resultado
		if (seFinalizó) {
			System.out.println(" Viaje finalizado. Batería descontada en 15%.");
		} else {
			System.out.println(" Error. La bicicleta no está en viaje o no existe.");
		}
	}

	
	private static void mostrarBicicletasOrdenadasAscendentePorNivelDeBateria(
			GestionDeViajeEnBicicleta administracionBici) {
		// 1. Llamar al método del gestor (ordena y retorna array)
		Bicicleta[] bicicletasOrdenadas = administracionBici.ordenarAscententeBicicletasPorNivelDeBateria();
		
		// 2. Mostrar
		System.out.println("\n===== BICICLETAS ORDENADAS POR BATERÍA =====");
		mostrarBicicleta(bicicletasOrdenadas);
	}


	private static void mostrarLasBicicletasUrbanasQueSeEncuentranEnViaje(
			GestionDeViajeEnBicicleta administracionBici) {
		// 1. Llamar al método del gestor (filtra y retorna array)
		Bicicleta[] bicicletasUrbanas = administracionBici.obtenerBicicletasUrbanasEnViaje();
		
		// 2. Verificar si hay resultados
		if (bicicletasUrbanas.length == 0) {
			System.out.println(" No hay bicicletas urbanas en viaje.");
		} else {
			System.out.println("\n===== BICICLETAS URBANAS EN VIAJE =====");
			mostrarBicicleta(bicicletasUrbanas);
		}
	}

	
	private static void mostrarLaBicicletaConMenorNivelDeBateria(
			GestionDeViajeEnBicicleta administracionBici) {
		// 1. Llamar al método del gestor
		Bicicleta bicicletaMenor = administracionBici.obtenerBicicletaConMenorNivelDeBateria();
		
		// 2. Verificar si existe
		if (bicicletaMenor == null) {
			System.out.println(" No hay bicicletas registradas.");
		} else {
			System.out.println("\n===== BICICLETA CON MENOR BATERÍA =====");
			System.out.println(bicicletaMenor.toString());
		}
	}

	private static TipoDeBicicleta ingresarTipoDeBicicleta(String mensaje) {
	    mostrarPorPantalla(mensaje);
	    mostrarPorPantalla("1 - URBANA\n2 - MONTANIA\n3 - PLEGABLE\n4 - CARRETERA\n5 - CARGA");
	    int opcion = ingreseEntero("Ingrese opción:");
	    
	    // Convertir número a enum
	    return TipoDeBicicleta.values()[opcion - 1];  
	}

	private static void mostrarBicicleta(Bicicleta[] bicicletas) {

		for (int i = 0; i < bicicletas.length; i++) {
			if (bicicletas[i] != null) {
				System.out.println(bicicletas[i].toString());
			}
		}
	}

	private static MenuPrincipal ingresarOpcionDelmenuPrincipal() {

		int opcion;
		do {
			mostrarPorPantalla(MenuPrincipal.obtenerMenuPrincipal());
			opcion = ingreseEntero("Ingrese una Opcion");
			if (opcion < 0 || opcion > MenuPrincipal.values().length) {
				System.out.println("Opcion Incorrecta.");
			}
		} while (opcion < 0 || opcion > MenuPrincipal.values().length);
		return MenuPrincipal.values()[opcion - 1];
	}

	private static int ingreseEntero(String mensaje) {
		mostrarPorPantalla(mensaje);
		return teclado.nextInt();
	}

	private static String ingresarString(String mensaje) {
		mostrarPorPantalla(mensaje);
		return teclado.next();
	}

	private static void mostrarPorPantalla(String mensaje) {

		System.out.println(mensaje);
	}

}
