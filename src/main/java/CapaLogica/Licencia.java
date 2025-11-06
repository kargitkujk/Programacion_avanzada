
package CapaLogica;

import java.time.LocalDate;

public class Licencia {
    private String idLicencia;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private int gruposAfectados;

    // Getters y setters
    public String getIdLicencia() {
        return idLicencia;
    }

    public void setIdLicencia(String idLicencia) {
        this.idLicencia = idLicencia;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public int getGruposAfectados() {
        return gruposAfectados;
    }

    public void setGruposAfectados(int gruposAfectados) {
        this.gruposAfectados = gruposAfectados;
    }
}
