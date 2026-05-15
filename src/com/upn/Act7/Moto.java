package com.upn.Act7;
//moto hereda de padre con extends
public class Moto extends Vehiculo {
	
//atributo propio de moto
	private int anchoManubrio;
//generamos constructores y con super() inicializamos los del padre
	public Moto(String marca, String modelo, String patente, int anchoManubrio) {
		super(marca, modelo, patente);
		this.anchoManubrio = anchoManubrio;
	}

	public int getAnchoManubrio() {
		return anchoManubrio;
	}

	public void setAnchoManubrio(int anchoManubrio) {
		this.anchoManubrio = anchoManubrio;
	}
	//funcion propia de moto
	public void hacerCaballo() {
		System.out.println("La moto esta haciendo caballito");
	}

	@Override
	public String toString() {
		return "Moto [anchoManubrio=" + anchoManubrio + "]";
	}
	
	
	
}
