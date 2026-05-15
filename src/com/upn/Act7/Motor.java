package com.upn.Act7;

public class Motor {
	
	private String numero;
	private double cilindrada;
	
	

	public Motor(String numero, double cilindrada) {
		super();
		this.numero = numero;
		this.cilindrada = cilindrada;
	
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public double getCilindrada() {
		return cilindrada;
	}

	public void setCilindrada(double cilindrada) {
		this.cilindrada = cilindrada;
	}	
	//funcion 
	public void arrancar() {
		System.out.println("Motor " + numero + " encendido");
		
		
	}

	@Override
	public String toString() {
		return "Motor [numero=" + numero + ", cilindrada=" + cilindrada + "]";
	}
	

}

