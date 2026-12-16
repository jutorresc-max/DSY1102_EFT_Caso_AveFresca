package com.mycompany.avefresca.model;

public class Pollo extends LoteDespacho {
    private String tipoCorte;
    private String categoria;

    public Pollo() {
    }

    public Pollo(String tipoCorte, String categoria, String codigo, double pesoKg, double cadenaFrio, String direccionEntrega, String estado, Cliente cliente) {
        super(codigo, pesoKg, cadenaFrio, direccionEntrega, estado, cliente);
        this.tipoCorte = tipoCorte;
        this.categoria = categoria;
    }

    public String getTipoCorte() {
        return tipoCorte;
    }

    public void setTipoCorte(String tipoCorte) {
        this.tipoCorte = tipoCorte;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    
    @Override
    public String getTipoProducto() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String getDetalleEspecifico() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public double calcularValorTotal() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String generarEtiqueta() {
        return super.generarEtiqueta(); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/OverriddenMethodBody
    }
    
    
    
}
