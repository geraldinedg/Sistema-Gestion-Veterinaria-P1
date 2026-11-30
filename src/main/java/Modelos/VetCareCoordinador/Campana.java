package Modelos;

public class Campana {
	
	  private int id;
	    private String nombre;
	    private String organizacion;

	    public Campana(int id, String nombre, String organizacion) {
	        this.id = id;
	        this.nombre = nombre;
	        this.organizacion = organizacion;
	    }

	    public int getId() { return id; }
	    public String getNombre() { return nombre; }
	    public String getOrganizacion() { return organizacion; }

	    public void setNombre(String nombre) { this.nombre = nombre; }
	    public void setOrganizacion(String organizacion) { this.organizacion = organizacion; }
	}