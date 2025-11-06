/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CapaLogica;

import CapaException.BDException;
import CapaException.PersonaException;
import CapaPersistencia.PersistenciaPersona;
import java.sql.SQLException;

/**
 *
 * @author Usuario
 */
/**
    *Metodo encargado de  comunicar con la persistencia
    * @throws PersonaException
    */
public class FachadaPersona {
    public void guardarPersonas(Persona perso) throws  Exception {
         PersistenciaPersona pers = new PersistenciaPersona();
         pers.guardarPersonas(perso);
      
    }
    public  Persona busquedaPorCi(String ci) throws PersonaException,Exception {
        Persona per = new Persona();
        PersistenciaPersona pers = new PersistenciaPersona();
        per = pers.busquedaPorCi(ci);
        return per;
    }
        
   public void eliminarPersona(String ci) throws PersonaException, Exception {
      PersistenciaPersona pers = new PersistenciaPersona();
        pers.eliminarPersona(ci);

    }
   // Llama al método de persistencia para registrar
    public void registrarUsuario(Login login) throws Exception {
        PersistenciaPersona pers = new PersistenciaPersona();
        pers.registrar(login);
    }

    // Llama al método de persistencia para iniciar sesión
    public boolean iniciarSesion(String usuario, String contrasenia) throws Exception {
        PersistenciaPersona pers = new PersistenciaPersona();
        return pers.iniciarSesion(usuario, contrasenia);
    }
}
