package com.upn.Act7;
import java.util.List;
import java.util.ArrayList;

public class Concesionaria {

	private String nombre;
	private List<Vehiculo> lista;//concesionaria conoce a muchos vehiculos
//generamos constructor
	public Concesionaria(String nombre) {
		this.nombre = nombre;
		this.lista = new ArrayList<>();
	}
	
	public void agregarVehiculo(Vehiculo v) {
		lista.add(v);
	}
	
	public void imprimeVehiculo() {
		int i = 1;
		for(Vehiculo  v: lista) {
			System.out.println("--- Vehiculo "+i+ " ---");
			System.out.println("* Marca: "+v.getMarca());
			System.out.println("* Modelo: "+v.getModelo());
			System.out.println("* Patente: "+v.getPatente());
			//validamos si es una moto o auto
			//si el vehiculo v es instancia de moto o de auto
			if(v instanceof Moto) {	
				//casting
				Moto m = (Moto) v; 
				System.out.println("* Ancho Manubrio: "+m.getAnchoManubrio());
				
			}else if(v instanceof Auto) {
				Auto a = (Auto) v;
				System.out.println("* Aire Acon.: "+ a.isTieneAire());
				 // Agregamos esto para ver el motor:
			    if(a.getMotor() != null) {
			        System.out.println("* Motor Nro: " + a.getMotor().getNumero());
			        System.out.println("* Cilindrada: " + a.getMotor().getCilindrada());
			}
			i++;
		}
	}
}
}
