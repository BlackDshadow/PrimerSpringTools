package com.upn.Act7;

public class Vehiculo {

	private String marca;
	private String modelo;
	private String patente;

	public Vehiculo(String marca, String modelo, String patente) {
		this.marca = marca;
		this.modelo = modelo;
		this.patente = patente;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getPatente() {
		return patente;
	}

	public void setPatente(String patente) {
		this.patente = patente;
	}

	public void acelerar() {
		System.out.println("Vehiculo esta acelerando");
	}

	public void frenar() {
		System.out.println("Vehiculo esta frenando");
	}

	public void encender() {
		System.out.println("Vehiculo esta encendiendo");
		
	}

	@Override
	public String toString() {
		return "Vehiculo [marca=" + marca + ", modelo=" + modelo + ", patente=" + patente + "]";
	}

	
}
