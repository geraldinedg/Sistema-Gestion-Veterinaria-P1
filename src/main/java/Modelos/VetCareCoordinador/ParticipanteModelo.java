package Modelos;

import java.util.ArrayList;
import java.util.List;

public class ParticipanteModelo {

	 private final List<Participantes> participantes = new ArrayList<>();
	    private int siguienteId = 1;

	    public Participantes agregar(String dueno, String animal, String especie,
	                                String genero, String raza, String campana) {
	        validar(dueno, animal, especie, genero, raza, campana);
	        Participantes p = new Participantes(siguienteId++, dueno.trim(), animal.trim(),
	                especie, genero, raza, campana.trim());
	        participantes.add(p);
	        return p;
	    }

	    public void editar(int id, String dueno, String animal, String especie,
	                       String genero, String raza, String campana) {
	        validar(dueno, animal, especie, genero, raza, campana);
	        Participantes p = buscarPorId(id);
	        p.setDueno(dueno.trim());
	        p.setAnimal(animal.trim());
	        p.setEspecie(especie);
	        p.setGenero(genero);
	        p.setRaza(raza);
	        p.setCampana(campana.trim());
	    }

	    public List<Participantes> listar() {
	        return new ArrayList<>(participantes);
	    }

	    public List<Participantes> buscar(String texto) {
	        String filtro = texto.trim().toLowerCase();
	        List<Participantes> resultado = new ArrayList<>();
	        for (Participantes p : participantes) {
	            if (p.getDueno().toLowerCase().contains(filtro)
	                    || p.getAnimal().toLowerCase().contains(filtro)
	                    || p.getCampana().toLowerCase().contains(filtro)) {
	                resultado.add(p);
	            }
	        }
	        return resultado;
	    }

	    public Participantes buscarPorId(int id) {
	        for (Participantes p : participantes) {
	            if (p.getId() == id) {
	                return p;
	            }
	        }
	        throw new IllegalArgumentException("No existe el participante con id " + id);
	    }

	    private void validar(String dueno, String animal, String especie,
	                         String genero, String raza, String campana) {
	        if (estaVacio(dueno)) throw new IllegalArgumentException("El nombre del dueño es obligatorio.");
	        if (estaVacio(animal)) throw new IllegalArgumentException("El nombre del animal es obligatorio.");
	        if (estaVacio(especie)) throw new IllegalArgumentException("Seleccione la especie.");
	        if (estaVacio(genero)) throw new IllegalArgumentException("Seleccione el género.");
	        if (estaVacio(raza)) throw new IllegalArgumentException("Seleccione la raza.");
	        if (estaVacio(campana)) throw new IllegalArgumentException("La campaña es obligatoria.");
	    }

	    private boolean estaVacio(String texto) {
	        return texto == null || texto.trim().isEmpty();
	    }
	}