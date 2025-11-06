/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CapaLogica;

import CapaException.BDException;
import CapaException.GrupoException;
import CapaPersistencia.PersistenciaGrupo;
import java.sql.SQLException;

/**
 *
 * @author Usuario
 */
/**
    *Metodo encargado de  comunicar con la persistencia
    * @throws PersonaException
    */
public class FachadaGrupo {
    public void guardarGrupos(Grupo grrupo) throws  Exception {
         PersistenciaGrupo grup = new PersistenciaGrupo();
         grup.guardarGrupos(grrupo);
      
    }
    public  Grupo busquedaPorIdGrupo(String idGrupo) throws GrupoException,Exception {
        Grupo gru = new Grupo();
        PersistenciaGrupo grup = new PersistenciaGrupo();
        gru = grup.busquedaPorIdGrupo(idGrupo);
        return gru;
    }
        
   public void eliminarGrupo(String idGrupo) throws GrupoException, Exception {
      PersistenciaGrupo grup = new PersistenciaGrupo();
        grup.eliminarGrupo(idGrupo);

    }
   
     // Llama al método de persistencia para registrar
    public void registrarUsuario(Login login) throws Exception {
        PersistenciaGrupo grup = new PersistenciaGrupo();
        grup.registrar(login);
    }

    // Llama al método de persistencia para iniciar sesión
    public boolean iniciarSesion(String usuario, String contrasenia) throws Exception {
        PersistenciaGrupo grup = new PersistenciaGrupo();
        return grup.iniciarSesion(usuario, contrasenia);
    }
  
}
