package com.mycompany.avefresca.model;

import java.util.Objects;

public class Cliente {
    private String rut;
    private String nombreComercial;
    private String telefono;

    public Cliente() {
    }
    

    public Cliente(String rut, String nombreComercial, String telefono) {
        this.rut = rut;
        this.nombreComercial = nombreComercial;
        this.telefono = telefono;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    @Override
    public String toString() {
        return nombreComercial + "(" + rut + ")";
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj)  {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Cliente otro = (Cliente) obj;
        return Objects.equals(this.rut, otro.rut);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(rut);
    }
          
}
