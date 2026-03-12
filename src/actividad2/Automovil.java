package actividad2;

public class Automovil {
//ATRIBUTOS
	String marca;
	String modelo;
	String nombreDueno;
	
	boolean estaEncendido;
	boolean estaAbierto;
	boolean estaVacio= true;
	
	int kilometraje=0;
	int nivelCombustible=0;
	
	public void llenarTanque() {	
		estaVacio=false;
		nivelCombustible=100;
	} 
	
	public void encender() {
		if(estaVacio || nivelCombustible==0) {
			System.out.println("ERROR: no hay combustible");
		}else {
			System.out.println("auto encendido");
			estaEncendido=true;
		}
	}
	
	public void avanzar() {
		if(estaEncendido && !estaVacio) {
			kilometraje+=10;
			nivelCombustible-=20;
			System.out.println("Avanzaste "+kilometraje+"km.");
		} else {
			System.out.println("No puede avanzar.");
		}
	}

	public void abrirPuertas() {
		if(estaEncendido == false) {
			System.out.println("Puertas abiertas");
			System.out.println("No se pueden abrir las puertas");
		}
	
	}

	public String mostrarEstado() {
		return "Automovil [marca=" + marca + ", modelo=" + modelo + ", nombreDueno=" + nombreDueno + ", estaEncendido="
				+ estaEncendido + ", estaAbierto=" + estaAbierto + ", estaVacio=" + estaVacio + ", kilometraje="
				+ kilometraje + ", nivelCombustible=" + nivelCombustible + "]";
	}
	
}
