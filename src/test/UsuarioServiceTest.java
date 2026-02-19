package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import base.Usuario;
import base.UsuarioService;

class UsuarioServiceTest {

	@Test
	void edad() {
		UsuarioService us = new UsuarioService();
		 assertEquals(us.calcularEdadEn10Anios(20),30);
		 assertNotEquals(us.calcularEdadEn10Anios(20),20);		 
	}
	@Test
	void mayorEdad() {
		UsuarioService us = new UsuarioService();
		assertTrue(us.esMayorDeEdad(20));
		assertFalse(us.esMayorDeEdad(15));
	}
	
	@Test
	void buscarUsuario() {
		UsuarioService us = new UsuarioService();
		assertNotNull(us.buscarUsuario(true));
		assertNull(us.buscarUsuario(false));
	}
	
	@Test
	void obtenerRoles() {
		UsuarioService us = new UsuarioService();
		String [] rolTest = {"USER", "ADMIN"};
		assertArrayEquals(us.obtenerRoles(), rolTest);
	}
	
	@Test
	void comprobarEdad() {
		UsuarioService us = new UsuarioService();
		assertThrows(IllegalArgumentException.class, () -> us.comprobarEdad(-5));
	}
	
	@Test
	void crearUsuario() {
		UsuarioService us = new UsuarioService();
		Usuario usuario1 = us.crearUsuario();
		Usuario usuario2 = new Usuario ("Ana", 25);
		assertEquals(usuario2, usuario1);
	}

}
