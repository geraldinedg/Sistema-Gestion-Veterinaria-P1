package Modelos;

	import java.util.ArrayList;
	import java.util.List;

	public class CampanaModelo {

	    private final List<Campana> campanas = new ArrayList<>();
	    private int siguienteId = 1;

	    public Campana agregar(String nombre, String organizacion) {
	        validar(nombre, organizacion);
	        Campana campana = new Campana(siguienteId++, nombre.trim(), organizacion.trim());
	        campanas.add(campana);
	        return campana;
	    }

	    public void editar(int id, String nombre, String organizacion) {
	        validar(nombre, organizacion);
	        Campana campana = buscarPorId(id);
	        campana.setNombre(nombre.trim());
	        campana.setOrganizacion(organizacion.trim());
	    }

	    public List<Campana> listar() {
	        return new ArrayList<>(campanas);
	    }

	    public List<Campana> buscar(String texto) {
	        List<Campana> resultado = new ArrayList<>();
	        String filtro = texto.trim().toLowerCase();
	        for (Campana c : campanas) {
	            if (c.getNombre().toLowerCase().contains(filtro)
	                    || c.getOrganizacion().toLowerCase().contains(filtro)) {
	                resultado.add(c);
	            }
	        }
	        return resultado;
	    }

	    public Campana buscarPorId(int id) {
	        for (Campana c : campanas) {
	            if (c.getId() == id) {
	                return c;
	            }
	            
	            
	        }
	        throw new IllegalArgumentException("No existe la campaña con id " + id);
	    }
	    
	    public boolean existePorNombre(String nombre) {
	        for (Campana c : campanas) {
	            if (c.getNombre().equalsIgnoreCase(nombre.trim())) {
	                return true;
	            }
	        }
	        return false;
	    }

	    private void validar(String nombre, String organizacion) {
	        if (nombre == null || nombre.trim().isEmpty()) {
	            throw new IllegalArgumentException("El nombre de la campaña es obligatorio.");
	        }
	        if (organizacion == null || organizacion.trim().isEmpty()) {
	            throw new IllegalArgumentException("La organización auspiciante es obligatoria.");
	        }
	    }
	}


