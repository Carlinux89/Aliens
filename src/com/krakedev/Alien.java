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

	public void imprimir() {
		String mensaje = "===== DATOS ALIENS=====" + "\n tamanio :" + tamanio + "\n color :" + color
				+ "\n numero Ojos :" + numeroOjos + "\n número Brazos :" + numeroBrazos + "\n número Pies :"
				+ numeroPies + "\n precio Extremidades :" + precioExtremidad + "\n precio Ojos :" + precioOjo
				+ "\n precio Cuerpo :" + precioCuerpo;
		System.out.println(mensaje);
	}

	public boolean agregarBrazos(int cantidadBrazos) {
		int totalExtremidades = this.numeroBrazos + this.numeroPies;
		if (totalExtremidades <= 10) {
			this.numeroBrazos = this.numeroBrazos + cantidadBrazos;
			// forma corta para la suma del lado izquiero+ lado derecho
//			this.numeroBrazos += cantidadBrazos;
			return true;
		} else {
			return false;
		}
	}

	public boolean agregarPiernas(int cantidadPiernas) {
		int totalExtremidades = this.numeroBrazos + this.numeroPies;
		if (totalExtremidades <= 10) {
			this.numeroPies += cantidadPiernas;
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
			return true;
		} else {
			return false;
		}
	}
}
