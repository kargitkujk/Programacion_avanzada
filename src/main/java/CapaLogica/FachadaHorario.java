/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CapaLogica;

import CapaException.BDException;
import CapaException.HorarioException;
import CapaPersistencia.PersistenciaHorario;
import java.sql.SQLException;

/**
 *
 * @author Usuario
 */
/**
    *Metodo encargado de  comunicar con la persistencia
    * @throws PersonaException
    */
public class FachadaHorario {
    public void guardarHorarios(Horario horar) throws  Exception {
         PersistenciaHorario hora = new PersistenciaHorario();
         hora.guardarHorarios(horar);
      
    }
    public  Horario busquedaPorIdHorario(String idHorario) throws HorarioException,Exception {
        Horario hor = new Horario();
        PersistenciaHorario hora = new PersistenciaHorario();
        hor = hora.busquedaPorIdHorario(idHorario);
        return hor;
    }
        
   public void eliminarHorario(String idHorario) throws HorarioException, Exception {
      PersistenciaHorario hora = new PersistenciaHorario();
        hora.eliminarHorario(idHorario);

    }
   
     // Llama al método de persistencia para registrar
    public void registrarUsuario(Login login) throws Exception {
        PersistenciaHorario hora = new PersistenciaHorario();
        hora.registrar(login);
    }

    // Llama al método de persistencia para iniciar sesión
    public boolean iniciarSesion(String usuario, String contrasenia) throws Exception {
        PersistenciaHorario hora = new PersistenciaHorario();
        return hora.iniciarSesion(usuario, contrasenia);
    }
  
}
