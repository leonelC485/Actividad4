package Ejercicio4Leo;

public class Main {

	public static void main(String[] args) {

		Cliente Muchachin1 = new Cliente("Alan", "Mancini", 27334324, 549112375, "Muchachin2000@gmail.muchachin",
				"Av.Rivadavia", "Monte grande", 1437, 242756, 'M', "VISA", 454545, "Muchachin black", 80000.0, 15000.0);

		Muchachin1.setDeuda_Tarjeta(Muchachin1.getDeuda_Tarjeta() + 5000);
		Muchachin1.setSaldo_Cliente(Muchachin1.getSaldo_Cliente()* 1.10);
		Muchachin1.setSaldo_Cliente(Muchachin1.getSaldo_Cliente() - Muchachin1.getDeuda_Tarjeta() );
		System.out.println("-------------Sesion iniciada-----------");
		System.out.println("Los datos del Muchachin son: ");
		Muchachin1.Datos_Muchachin();
	}

}