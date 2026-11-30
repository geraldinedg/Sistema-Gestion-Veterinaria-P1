package Modelos;

public class UsuarioSistema {


	    private final int idUsuarioSistema;
	    private final int idRol;
	    private final String logeo;
	    private final String clave;
	    private boolean activo;

	    public UsuarioSistema(int idUsuarioSistema, int idRol, String logeo, String clave) {
	        this.idUsuarioSistema = idUsuarioSistema;
	        this.idRol = idRol;
	        this.logeo = logeo;
	        this.clave = clave;
	        this.activo = true;
	    }

	    public int getIdUsuarioSistema() { return idUsuarioSistema; }
	    public int getIdRol() { return idRol; }
	    public String getLogeo() { return logeo; }
	    public String getClave() { return clave; }
	    public boolean isActivo() { return activo; }

	    public void setActivo(boolean activo) { this.activo = activo; }
	}
