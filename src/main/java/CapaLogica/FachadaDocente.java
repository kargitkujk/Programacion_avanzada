/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CapaLogica;

import CapaException.BDException;
import CapaException.DocenteException;
import CapaPersistencia.PersistenciaDocente;
import java.sql.SQLException;

/**
 *
 * @author Usuario
 */
/**
    *Metodo encargado de  comunicar con la persistencia
    * @throws PersonaException
    */
public class FachadaDocente {
    public void guardarDocentes(Docente docen) throws  Exception {
         PersistenciaDocente doce = new PersistenciaDocente();
         doce.guardarDocentes(docen);
      
    }
    public  Docente busquedaPorIdDocente(String idDocente) throws DocenteException,Exception {
        Docente doc = new Docente();
        PersistenciaDocente doce = new PersistenciaDocente();
        doc = doce.busquedaPorIdDocente(idDocente);
        return doc;
    }
        
   public void eliminarDocente(String idDocente) throws DocenteException, Exception {
      PersistenciaDocente doce = new PersistenciaDocente();
        doce.eliminarDocente(idDocente);

    }
   
   public void actualizarDocente(Docente docen) throws Exception {
        PersistenciaDocente doce = new PersistenciaDocente();
        doce.actualizarDocente(docen);
    }
   
     // Llama al método de persistencia para registrar
    public void registrarUsuario(Login login) throws Exception {
        PersistenciaDocente doce = new PersistenciaDocente();
        doce.registrar(login);
    }

    // Llama al método de persistencia para iniciar sesión
    public boolean iniciarSesion(String usuario, String contrasenia) throws Exception {
        PersistenciaDocente doce = new PersistenciaDocente();
        return doce.iniciarSesion(usuario, contrasenia);
    }
  
}
