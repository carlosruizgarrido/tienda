package com.miempresa.entidad;

public class ProductoTest {

	void testGetNombre() {
		Producto prod1 = new Producto("Aceite", 30.6);
		String result = prod1.getNombre();
	}
	
	void testGetPrecio() {
		Producto prod1 = new Producto("Aceite", 30.6);
		double result = prod1.getPrecio();
	}
	
	void testSetNombre() {
		Producto prod1 = new Producto("Aceite", 30.6);
		prod1.setNombre("Pan");
		String result = prod1.getNombre();
	}
	
	void testSetPrecio(double prec) {
		Producto prod1 = new Producto("Aceite", 30.6);
		prod1.setPrecio(5.5);
		double result = prod1.getPrecio();
		double resultEsp = 5.5;
		if (prod1.getPrecio() < 0) {
			System.out.println("Error, no puede tener un precio en negativo");
		}
	}
}