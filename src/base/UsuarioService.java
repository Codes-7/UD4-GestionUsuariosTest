package base;

public class UsuarioService {

    // assertEquals / assertNotEquals
    public int calcularEdadEn10Anios(int edad) {
        return edad + 10;
    }

    // assertTrue / assertFalse
    public boolean esMayorDeEdad(int edad) {
        return edad >= 18;
    }

    // assertNull / assertNotNull
    public Usuario buscarUsuario(boolean existe) {
        if (existe) {
            return new Usuario("Ana", 25);
        }
        return null;
    }

    // assertArrayEquals
    public String[] obtenerRoles() {
        return new String[]{"USER", "ADMIN"};
    }

    // assertThrows / assertDoesNotThrow
    public void comprobarEdad(int edad) {
        if (edad < 0) {
            throw new IllegalArgumentException("Edad no válida");
        }
    }

    // assertEquals con objetos
    public Usuario crearUsuario() {
        return new Usuario("Ana", 25);
    }
}
