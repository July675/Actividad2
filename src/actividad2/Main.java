package actividad2;

public class Main {

	public static void main(String[] args) {
	Automovil auto1= new Automovil();
	auto1.marca= "AWM";
	auto1.modelo= "Z3";
	auto1.nombreDueno= "Mikel";

	auto1.avanzar();
	auto1.llenarTanque();
	auto1.encender();
	auto1.avanzar();
	auto1.mostrarEstado();
	
	
	Automovil auto2= new Automovil();
	auto2.marca= "Peugeot";
	auto2.modelo= "208";
	auto2.nombreDueno= "Mariano";

	auto2.avanzar();
	auto2.llenarTanque();
	auto2.encender();
	auto2.avanzar();
	auto2.mostrarEstado();
	}

}
