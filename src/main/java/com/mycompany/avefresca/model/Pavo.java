package com.mycompany.avefresca.model;

public class Pavo extends LoteDespacho {
    private String presentacion;
    private int diasDuracion;

    public Pavo() {
    }

    public Pavo(String presentacion, int diasDuracion, String codigo, double pesoKg, double cadenaFrio, String direccionEntrega, String estado, Cliente cliente) {
        super(codigo, pesoKg, cadenaFrio, direccionEntrega, estado, cliente);
        this.presentacion = presentacion;
        this.diasDuracion = diasDuracion;
    }

    public String getPresentacion() {
        return presentacion;
    }

    public void setPresentacion(String presentacion) {
        this.presentacion = presentacion;
    }

    public int getDiasDuracion() {
        return diasDuracion;
    }

    public void setDiasDuracion(int diasDuracion) {
        this.diasDuracion = diasDuracion;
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
