package transporte;

public class Transporte {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Carro car=new Carro();
		car.color="Rojo";
		car.puertas=4;
		car.velocidad=180;
		car.Encender(true);
		car.Acelerar();
		car.Detener(true);
		car.apagar(true);
		car.MostrarCarro();
		car.tipo="Sedan";
		

	}

}
