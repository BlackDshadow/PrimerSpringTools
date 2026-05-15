package com.upn.Act7;

public class Auto extends Vehiculo {
	private Motor motor;
	private boolean tieneAire;
	
	
//creamos constructor
	public Auto(String marca, String modelo, String patente, boolean tieneAire, Motor motor) {
		//con super inicializa el constructor del padre
		super(marca, modelo, patente);
		this.tieneAire = tieneAire;
		this.motor=motor;  //asignacion motor que recibe
	}
	
//implementamos get and set auto  y  de Motor
	
	
		public Motor getMotor() {
			return motor;
		}

		public void setMotor(Motor motor) {
			this.motor = motor;
		}

	
	
	public boolean isTieneAire() {
		return tieneAire;
	}

	public void setTieneAire(boolean tieneAire) {
		this.tieneAire = tieneAire;
	}
	//metodo propio prender aire
	public void prenderAire() {
		this.tieneAire = true;
	}
	//netodo propio apagar aire
	public void apagarAire() {
		this.tieneAire = false;
	}
	//funcion propia informar aire, hacemos validaciones
	public void informaAire() {
		if(this.tieneAire == true) {
			System.out.println("Tiene aire acondicionado encendido");
		}else {
			System.out.println("Tiene aire acondicionado apagado");
		}
	}

	@Override
	public String toString() {
		return "Auto [tieneAire=" + tieneAire + "]";
	}
	@Override
    public void encender() {
        super.encender(); // Llama a Vehiculo esta encendiendo
        if (motor != null) {
            motor.arrancar(); //  mensaje del motor
        }
    }
	
	
}
