/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CapaLogica;

import CapaException.BDException;
import CapaException.LicenciaException;
import CapaPersistencia.PersistenciaLicencia;
import java.sql.SQLException;

/**
 *
 * @author Usuario
 */
/**
    *Metodo encargado de  comunicar con la persistencia
    * @throws PersonaException
    */
public class FachadaLicencia {
    public void guardarLicencias(Licencia licen) throws  Exception {
         PersistenciaLicencia lice = new PersistenciaLicencia();
         lice.guardarLicencias(licen);
      
    }
    public  Licencia busquedaPorIdLicencia(String idLicencia) throws LicenciaException,Exception {
        Licencia lic = new Licencia();
        PersistenciaLicencia lice = new PersistenciaLicencia();
        lic = lice.busquedaPorIdLicencia(idLicencia);
        return lic;
    }
        
   public void eliminarLicencia(String idLicencia) throws LicenciaException, Exception {
      PersistenciaLicencia lice = new PersistenciaLicencia();
        lice.eliminarLicencia(idLicencia);

    }
   
     // Llama al método de persistencia para registrar
    public void registrarUsuario(Login login) throws Exception {
        PersistenciaLicencia lice = new PersistenciaLicencia();
        lice.registrar(login);
    }

    // Llama al método de persistencia para iniciar sesión
    public boolean iniciarSesion(String usuario, String contrasenia) throws Exception {
        PersistenciaLicencia lice = new PersistenciaLicencia();
        return lice.iniciarSesion(usuario, contrasenia);
    }
  
}
