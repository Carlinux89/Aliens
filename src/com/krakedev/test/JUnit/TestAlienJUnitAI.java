package com.krakedev.test.JUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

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

	/**
	 * Caso válido: Agrega brazos cuando el alien no tiene extremidades.
	 */
	@Test
	public void testAgregarBrazosValido() {

		Alien alien = new Alien(10, "Verde");

		boolean resultado = alien.agregarBrazos(4);

		assertTrue(resultado);
		assertEquals(4, alien.getNumeroBrazos());
		assertEquals(0, alien.getNumeroPies());
	}

	/**
	 * Caso válido: Agrega piernas cuando el alien no tiene extremidades.
	 */
	@Test
	public void testAgregarPiernasValido() {

		Alien alien = new Alien(10, "Azul");

		boolean resultado = alien.agregarPiernas(3);

		assertTrue(resultado);
		assertEquals(3, alien.getNumeroPies());
		assertEquals(0, alien.getNumeroBrazos());
	}

	/**
	 * Caso combinado: Primero agrega brazos y luego piernas.
	 */
	@Test
	public void testAgregarBrazosLuegoPiernas() {

		Alien alien = new Alien(15, "Rojo");

		boolean resultadoBrazos = alien.agregarBrazos(4);
		boolean resultadoPiernas = alien.agregarPiernas(2);

		assertTrue(resultadoBrazos);
		assertTrue(resultadoPiernas);

		assertEquals(4, alien.getNumeroBrazos());
		assertEquals(2, alien.getNumeroPies());
	}

	/**
	 * Caso combinado: Primero agrega piernas y luego brazos.
	 */
	@Test
	public void testAgregarPiernasLuegoBrazos() {

		Alien alien = new Alien(15, "Negro");

		boolean resultadoPiernas = alien.agregarPiernas(5);
		boolean resultadoBrazos = alien.agregarBrazos(3);

		assertTrue(resultadoPiernas);
		assertTrue(resultadoBrazos);

		assertEquals(5, alien.getNumeroPies());
		assertEquals(3, alien.getNumeroBrazos());
	}

	/**
	 * Caso límite: El total actual es exactamente 10. Según la implementación,
	 * todavía permite agregar.
	 */
	@Test
	public void testAgregarBrazosConTotalExactamenteDiez() {

		Alien alien = new Alien(20, "Morado");

		alien.agregarBrazos(5);
		alien.agregarPiernas(5);

		boolean resultado = alien.agregarBrazos(1);

		assertTrue(resultado);
		assertEquals(6, alien.getNumeroBrazos());
		assertEquals(5, alien.getNumeroPies());
	}

	/**
	 * Caso límite: El total actual es exactamente 10. Según la implementación,
	 * todavía permite agregar piernas.
	 */
	@Test
	public void testAgregarPiernasConTotalExactamenteDiez() {

		Alien alien = new Alien(20, "Amarillo");

		alien.agregarBrazos(6);
		alien.agregarPiernas(4);

		boolean resultado = alien.agregarPiernas(2);

		assertTrue(resultado);
		assertEquals(6, alien.getNumeroBrazos());
		assertEquals(6, alien.getNumeroPies());
	}

	/**
	 * Caso inválido: Ya tiene más de 10 extremidades. No debe permitir agregar más
	 * brazos.
	 */
	@Test
	public void testAgregarBrazosRechazado() {

		Alien alien = new Alien(20, "Gris");

		alien.agregarBrazos(8);
		alien.agregarPiernas(4);

		int brazosAntes = alien.getNumeroBrazos();

		boolean resultado = alien.agregarBrazos(2);

		assertFalse(resultado);
		assertEquals(brazosAntes, alien.getNumeroBrazos());
	}

	/**
	 * Caso inválido: Ya tiene más de 10 extremidades. No debe permitir agregar más
	 * piernas.
	 */
	@Test
	public void testAgregarPiernasRechazado() {

		Alien alien = new Alien(20, "Celeste");

		alien.agregarBrazos(7);
		alien.agregarPiernas(5);

		int piernasAntes = alien.getNumeroPies();

		boolean resultado = alien.agregarPiernas(1);

		assertFalse(resultado);
		assertEquals(piernasAntes, alien.getNumeroPies());
	}

	/**
	 * Valida que el precio total inicial sea igual al precio del cuerpo.
	 */
	@Test
	public void testPrecioTotalInicial() {

		Alien alien = new Alien(10, "Verde");

		assertEquals(2.0, alien.getPrecioTotal(), DELTA);
	}

	/**
	 * Valida el cálculo del precio total después de agregar extremidades.
	 */
	@Test
	public void testPrecioTotalConExtremidades() {

		Alien alien = new Alien(10, "Azul");

		alien.agregarBrazos(2);
		alien.agregarPiernas(2);

		assertEquals(6.0, alien.getPrecioTotal(), DELTA);
	}

	/**
	 * Valida el cálculo del precio total después de agregar ojos.
	 */
	@Test
	public void testPrecioTotalConOjos() {

		Alien alien = new Alien(10, "Rojo");

		alien.agregarOjos(3);

		assertEquals(3.5, alien.getPrecioTotal(), DELTA);
	}

	/**
	 * Valida el cálculo del precio total combinando brazos, piernas y ojos.
	 */
	@Test
	public void testPrecioTotalCombinado() {

		Alien alien = new Alien(20, "Negro");

		alien.agregarBrazos(2);
		alien.agregarPiernas(2);
		alien.agregarOjos(3);

		assertEquals(15.0, alien.getPrecioTotal(), DELTA);
	}

	@Test
	public void testAgregarOjosValidoTamanioPequenio() {

		Alien alien = new Alien(8, "Verde");

		boolean resultado = alien.agregarOjos(3);

		assertTrue(resultado);
		assertEquals(3, alien.getNumeroOjos());
	}

	@Test
	public void testAgregarOjosExcediendoLimiteTamanioPequenio() {

		Alien alien = new Alien(8, "Verde");

		boolean resultado = alien.agregarOjos(4);

		assertFalse(resultado);
		assertEquals(0, alien.getNumeroOjos());
	}

	@Test
	public void testAgregarOjosValidoTamanioMediano() {

		Alien alien = new Alien(15, "Azul");

		boolean resultado = alien.agregarOjos(5);

		assertTrue(resultado);
		assertEquals(5, alien.getNumeroOjos());
	}

	@Test
	public void testAgregarOjosValidoTamanioGrande() {

		Alien alien = new Alien(25, "Rojo");

		boolean resultado = alien.agregarOjos(7);

		assertTrue(resultado);
		assertEquals(7, alien.getNumeroOjos());
	}

	@Test
	public void testAgregarOjosAcumuladosExcedeLimite() {

		Alien alien = new Alien(15, "Negro");

		alien.agregarOjos(4);

		boolean resultado = alien.agregarOjos(2);

		assertFalse(resultado);

		assertEquals(4, alien.getNumeroOjos());
	}

	@Test
	public void testPrecioTotalNoCambiaCuandoAgregarOjosFalla() {

		Alien alien = new Alien(15, "Morado");

		alien.agregarOjos(5);

		double precioAntes = alien.getPrecioTotal();

		boolean resultado = alien.agregarOjos(1);

		assertFalse(resultado);
		assertEquals(precioAntes, alien.getPrecioTotal(), DELTA);
	}
}
