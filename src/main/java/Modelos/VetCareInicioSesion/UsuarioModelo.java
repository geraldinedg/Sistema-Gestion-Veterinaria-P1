package Modelos;


import java.util.ArrayList;
import java.util.List;

public class UsuarioModelo {

	 private final List<Rol> roles = new ArrayList<>();
	    private final List<UsuarioSistema> usuarios = new ArrayList<>();

	    // Datos de prueba: un usuario por rol (los mismos roles del combo de la ventana).
	    public UsuarioModelo() {
	        roles.add(new Rol(1, "Administrador"));
	        roles.add(new Rol(2, "Veterinario"));
	        roles.add(new Rol(3, "Asistente"));
	        roles.add(new Rol(4, "Coordinador"));

	        usuarios.add(new UsuarioSistema(1, 1, "administrador", "admin123"));
	        usuarios.add(new UsuarioSistema(2, 2, "veterinario", "vet123"));
	        usuarios.add(new UsuarioSistema(3, 3, "asistente", "asist123"));
	        usuarios.add(new UsuarioSistema(4, 4, "coordinador", "coord123"));
	    }

	    public UsuarioSistema autenticar(String nombreRol, String clave) {
	        if (nombreRol == null || nombreRol.trim().isEmpty()) {
	            throw new IllegalArgumentException("Seleccione un rol.");
	        }
	        if (clave == null || clave.isEmpty()) {
	            throw new IllegalArgumentException("Introduzca su contraseña, por favor.");
	        }

	        Rol rol = buscarRolPorNombre(nombreRol);
	        for (UsuarioSistema u : usuarios) {
	            if (u.getIdRol() == rol.getIdRol() && u.isActivo() && u.getClave().equals(clave)) {
	                return u;
	            }
	        }
	        throw new IllegalArgumentException("Introduzca la contraseña correcta, por favor.");
	    }

	    public Rol buscarRol(int idRol) {
	        for (Rol r : roles) {
	            if (r.getIdRol() == idRol) {
	                return r;
	            }
	        }
	        throw new IllegalArgumentException("No existe el rol con id " + idRol);
	    }

	    private Rol buscarRolPorNombre(String nombre) {
	        for (Rol r : roles) {
	            if (r.getNombreRol().equalsIgnoreCase(nombre.trim())) {
	                return r;
	            }
	        }
	        throw new IllegalArgumentException("El rol no existe.");
	    }
	}