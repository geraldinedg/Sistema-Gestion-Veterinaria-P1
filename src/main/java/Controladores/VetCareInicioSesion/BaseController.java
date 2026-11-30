/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controladores.VetCareInicioSesion;

import Controladores.VetCareCoordinador.*;

/**
 *
 * @author User
 */
public abstract class BaseController { //UNICA CLASE ABSTRACTA PARA VALIDACIONES//
    
    
    	//RECIBE UNA EXEPCION Y MUESTRA UN MENSAJE EN LA CONSOLA DE ERRORES (ERR) //
	protected void manejarError(Exception e) { 
		System.err.println("Error: " + e.getMessage());
	}
	
	//VALIDA EL ID. DEBE SER MAYOR A 0 
	protected boolean validarId (int id) {
		return id > 0; 
	}
	
	
	//VALIDA EL TEXTO DEL USUARIO. NO PUEDE ESTAR VACIO O SER NULO//
	protected boolean validarTextos(String texto) {
		if (texto == null) {
			return false;
		}
		if (texto.trim().isEmpty()) {
			return false;
		}
		
		return true;
	}
	
	//FUNCIONA CON CUALQUIER OBJETO.SU PROPOSITO ES LANZAR UNA EXCEPCION NO VERIFICADA//
	protected void validarNoNulo(Object obj, String nombreCampo) {
		if (obj == null) { 
			throw new IllegalArgumentException(nombreCampo + " no puede ser nulo"); 
		}
	}
}

