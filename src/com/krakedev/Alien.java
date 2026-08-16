package com.krakedev;

public class Alien {

	private int tamanio;
	private String color;
	private int numeroOjos;
	private int numeroBrazos;
	private int numeroPies;
	private double precioExtremidad;
	private double precioOjo;
	private double precioCuerpo;
	private double precioTotal;

	public Alien(int tamanio, String color) {

		if (tamanio < 5) {
			this.tamanio = 5;
		} else if (tamanio > 30) {
			this.tamanio = 30;
		} else {
			this.tamanio = tamanio;
		}
		this.color = color;
		this.precioCuerpo = this.tamanio * 0.20;
		this.precioExtremidad = this.tamanio * 0.10;
		this.precioOjo = this.tamanio * 0.05;
		this.precioTotal = 0.0;
		calcularPrecioTotal();
	}

	public int getTamanio() {
		return tamanio;
	}

	public String getColor() {
		return color;
	}

	public int getNumeroOjos() {
		return numeroOjos;
	}

	public int getNumeroBrazos() {
		return numeroBrazos;
	}

	public int getNumeroPies() {
		return numeroPies;
	}

	public double getPrecioExtremidad() {
		return precioExtremidad;
	}

	public double getPrecioOjo() {
		return precioOjo;
	}

	public double getPrecioCuerpo() {
		return precioCuerpo;
	}

	public double getPrecioTotal() {
		return precioTotal;
	}

	public void imprimir() {
		String mensaje = "===== DATOS ALIENS=====" + "\n tamanio :" + tamanio + "\n color :" + color
				+ "\n numero Ojos :" + numeroOjos + "\n número Brazos :" + numeroBrazos + "\n número Pies :"
				+ numeroPies + "\n precio Extremidades :" + precioExtremidad + "\n precio Ojos :" + precioOjo
				+ "\n precio Cuerpo :" + precioCuerpo + "\n precio Total :" + precioTotal;
		System.out.println(mensaje);
	}

	public boolean agregarBrazos(int cantidadBrazos) {
		int totalExtremidades = this.numeroBrazos + this.numeroPies;
		if (totalExtremidades <= 10) {
			this.numeroBrazos = this.numeroBrazos + cantidadBrazos;
			// forma corta para la suma del lado izquiero+ lado derecho
//			this.numeroBrazos += cantidadBrazos;
			calcularPrecioTotal();
			return true;
		} else {
			return false;
		}
	}

	public boolean agregarPiernas(int cantidadPiernas) {
		int totalExtremidades = this.numeroBrazos + this.numeroPies;
		if (totalExtremidades <= 10) {
			this.numeroPies += cantidadPiernas;
			calcularPrecioTotal();
			return true;
		} else {
			return false;
		}
	}

	public boolean agregarOjos(int cantidadOjos) {

		int maximoOjos = 0;

		if (this.tamanio >= 5 && this.tamanio <= 10) {
			maximoOjos = 3;
		} else if (this.tamanio > 10 && this.tamanio <= 20) {
			maximoOjos = 5;
		} else if (this.tamanio > 20 && this.tamanio <= 30) {
			maximoOjos = 7;
		}

		if ((numeroOjos + cantidadOjos) <= maximoOjos) {
			numeroOjos += cantidadOjos;
			calcularPrecioTotal();
			return true;
		} else {
			return false;
		}
	}

	public void calcularPrecioTotal() {
		int totalExtremidades = this.numeroBrazos + this.numeroPies;

		this.precioTotal = this.precioCuerpo + (totalExtremidades * this.precioExtremidad)
				+ (this.numeroOjos * this.precioOjo);
	}

}
