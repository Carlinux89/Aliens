package com.krakedev.test.JUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.krakedev.Alien;

public class TestAlienUnit {

	private static final double DELTA = 0.0001;

	/**
	 * Valida la restricción inferior del tamaño. Cuando el tamaño es menor que 5
	 * debe asignarse 5. También valida el cálculo de precios.
	 */
	@Test
	public void testConstructorTamanioMenorA5() {

		Alien alien = new Alien(3, "Verde");

		assertEquals(5, alien.getTamanio());
		assertEquals("Verde", alien.getColor());

		assertEquals(1.0, alien.getPrecioCuerpo(), DELTA);
		assertEquals(0.5, alien.getPrecioExtremidad(), DELTA);
		assertEquals(0.25, alien.getPrecioOjo(), DELTA);
	}

	/**
	 * Valida la restricción superior del tamaño. Cuando el tamaño es mayor que 30
	 * debe asignarse 30. También valida el cálculo de precios.
	 */
	@Test
	public void testConstructorTamanioMayorA30() {

		Alien alien = new Alien(40, "Azul");

		assertEquals(30, alien.getTamanio());
		assertEquals("Azul", alien.getColor());

		assertEquals(6.0, alien.getPrecioCuerpo(), DELTA);
		assertEquals(3.0, alien.getPrecioExtremidad(), DELTA);
		assertEquals(1.5, alien.getPrecioOjo(), DELTA);
	}

	/**
	 * Valida que cuando el tamaño está dentro del rango permitido se conserve el
	 * valor recibido.
	 */
	@Test
	public void testConstructorTamanioValido() {

		Alien alien = new Alien(20, "Rojo");

		assertEquals(20, alien.getTamanio());
		assertEquals("Rojo", alien.getColor());

		assertEquals(4.0, alien.getPrecioCuerpo(), DELTA);
		assertEquals(2.0, alien.getPrecioExtremidad(), DELTA);
		assertEquals(1.0, alien.getPrecioOjo(), DELTA);
	}

	/**
	 * Valida que los atributos numéricos que no son modificados por el constructor
	 * mantengan su valor inicial.
	 */
	@Test
	public void testValoresInicialesDeExtremidadesYOjos() {

		Alien alien = new Alien(15, "Morado");

		assertEquals(0, alien.getNumeroOjos());
		assertEquals(0, alien.getNumeroBrazos());
		assertEquals(0, alien.getNumeroPies());
	}
}