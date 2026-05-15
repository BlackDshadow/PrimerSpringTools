package com.upn.Act7;

public class Main {

	public static void main(String[] args) {
		//creamos motor
		Motor motorFerrari = new Motor("V8-900", 4.0);
		
		//Crear Auto 
		Auto a1 = new Auto("Ferrari", "SF90", "P01", true, motorFerrari);
		a1.encender();
		a1.acelerar();
		a1.frenar();
		a1.prenderAire();
		a1.informaAire();
		
		
		//Crear Moto
		Moto m1 = new Moto("Bajaj", "Torito", "P02", 66);
		m1.encender();
		m1.acelerar();
		m1.hacerCaballo();
		m1.frenar();
		
		System.out.println("------------------");
		//Concesionario
		Concesionaria c = new Concesionaria("PANDERO SA");
		c.agregarVehiculo(a1);
		c.agregarVehiculo(m1);
		c.imprimeVehiculo();
	}

}
