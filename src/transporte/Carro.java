package transporte;

public class Carro {
	double velocidad;
	String color;
	String tipo;
	int puertas;
	
	public void Acelerar() {
		if(velocidad>0) {
			System.out.println("El carro acelero hasta "+velocidad+" km/h");
		} else {
			System.out.println("El carro no aumento velocidad");
		}
	}
	public void Detener(Boolean frenar) {
		if(frenar==true && velocidad<0) {
			System.out.println("El carro se detuvo");
		} else {
			System.out.println("El carro sigue en movimiento");
		}
	}
	public void Encender(boolean encender) {
		if(encender!=false) {
			System.out.println("El carro se ha encendido");
	          } else {
	        	              System.out.println("El carro no se ha encendido");
		}
	}
   public void apagar(boolean apagar) {
	   if(apagar!=true) {
		   System.out.println("El carro se ha apagado");
		            } else {
		            	System.out.println("El carro sigue encendido");
	   }
   }
   public void MostrarCarro() {
		System.out.println("El carro es de color " + color);
		System.out.println("El carro es del tipo " + tipo);
		System.out.println("Las puertas del carro son: "+ puertas);
   }
}
