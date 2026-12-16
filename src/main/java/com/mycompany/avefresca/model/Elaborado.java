package com.mycompany.avefresca.model;

public class Elaborado extends LoteDespacho {
    private String producto;
    private int cantidadCajas;

    public Elaborado() {
    }

    public Elaborado(String producto, int cantidadCajas, String codigo, double pesoKg, double cadenaFrio, String direccionEntrega, String estado, Cliente cliente) {
        super(codigo, pesoKg, cadenaFrio, direccionEntrega, estado, cliente);
        this.producto = producto;
        this.cantidadCajas = cantidadCajas;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public int getCantidadCajas() {
        return cantidadCajas;
    }

    public void setCantidadCajas(int cantidadCajas) {
        this.cantidadCajas = cantidadCajas;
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
