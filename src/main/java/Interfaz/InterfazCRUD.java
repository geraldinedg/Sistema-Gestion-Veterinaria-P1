/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaz;
import java.util.List;
/**
 *
 * @author User
 */
public interface InterfazCRUD <T, ID>{
	
	//CRUD 
			void crear(T entidad); //CREATE
			
			T buscarPorId(ID id);  //READ
			
			List<T>  listarTodos(); //READ
			
			void actualizar(T entidad); //UPDATE
			
			void eliminar(ID id); //DELETE
			
			


}
