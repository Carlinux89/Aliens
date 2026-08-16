package com.krakedev.test.JUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

import com.krakedev.Alien;

public class TestAlienJUnitAI {

	private static final double DELTA = 0.0001;

	/**
	 * Valida que un tamaño menor al mínimo permitido sea ajustado automáticamente a
	 * 5.
	 */
	@Test
	public void testTamanioMenorAlMinimo() {

		Alien alien = new Alien(3, "Verde");

		assertEquals(5, alien.getTamanio());
		assertEquals("Verde", alien.getColor());

		assertEquals(1.0, alien.getPrecioCuerpo(), DELTA);
		assertEquals(0.5, alien.getPrecioExtremidad(), DELTA);
		assertEquals(0.25, alien.getPrecioOjo(), DELTA);
	}

	/**
	 * Valida que un tamaño mayor al máximo permitido sea ajustado automáticamente a
	 * 30.
	 */
	@Test
	public void testTamanioMayorAlMaximo() {

		Alien alien = new Alien(50, "Azul");

		assertEquals(30, alien.getTamanio());
		assertEquals("Azul", alien.getColor());

		assertEquals(6.0, alien.getPrecioCuerpo(), DELTA);
		assertEquals(3.0, alien.getPrecioExtremidad(), DELTA);
		assertEquals(1.5, alien.getPrecioOjo(), DELTA);
	}

	/**
	 * Valida que un tamaño dentro del rango permitido se conserve sin
	 * modificaciones.
	 */
	@Test
	public void testTamanioDentroDelRango() {

		Alien alien = new Alien(20, "Rojo");

		assertEquals(20, alien.getTamanio());
		assertEquals("Rojo", alien.getColor());

		assertEquals(4.0, alien.getPrecioCuerpo(), DELTA);
		assertEquals(2.0, alien.getPrecioExtremidad(), DELTA);
		assertEquals(1.0, alien.getPrecioOjo(), DELTA);
	}

	/**
	 * Valida los valores iniciales de ojos, brazos y pies.
	 */
	@Test
	public void testValoresIniciales() {

		Alien alien = new Alien(15, "Morado");

		assertEquals(0, alien.getNumeroOjos());
		assertEquals(0, alien.getNumeroBrazos());
		assertEquals(0, alien.getNumeroPies());
	}

	/**
	 * Valida específicamente las fórmulas de cálculo de precios para un tamaño
	 * válido.
	 */
	@Test
	public void testCalculoDePrecios() {

		Alien alien = new Alien(10, "Negro");

		assertEquals(2.0, alien.getPrecioCuerpo(), DELTA); // 10 * 20%
		assertEquals(1.0, alien.getPrecioExtremidad(), DELTA); // 10 * 10%
		assertEquals(0.5, alien.getPrecioOjo(), DELTA); // 10 * 5%
	}

	/**
	 * Ejecuta el método imprimir para cubrir sus líneas. No valida la salida porque
	 * únicamente imprime información en consola.
	 */
	@Test
	public void testImprimir() {

		Alien alien = new Alien(12, "Amarillo");

		assertNotNull(alien);

		alien.imprimir();
	}
}
