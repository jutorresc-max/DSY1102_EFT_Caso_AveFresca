package com.mycompany.avefresca.model;

public abstract class LoteDespacho implements Etiquetable {
    private String codigo;
    private double pesoKg;
    private String cadenaFrio;
    private String direccionEntrega;
    private String estado;
    private Cliente cliente;

    public LoteDespacho() {
    }

    public LoteDespacho(String codigo, double pesoKg, String cadenaFrio, String direccionEntrega, String estado, Cliente cliente) {
        this.codigo = codigo;
        this.pesoKg = pesoKg;
        this.cadenaFrio = cadenaFrio;
        this.direccionEntrega = direccionEntrega;
        this.estado = estado;
        this.cliente = cliente;
    }
    
    public abstract String getTipoProducto();
    public abstract String getDetalleEspecifico();
    public abstract double calcularValorTotal();
    
    public double calcularValorTotal(double porcentajeAdicional) {
        double base = calcularValorTotal();
        return base+(base*(porcentajeAdicional /100.0));
    }

    @Override
    public String generarEtiqueta(){
        return "Lote" + codigo + "| Cadena de frio: " + cadenaFrio;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    public String getCadenaFrio() {
        return cadenaFrio;
    }

    public void setCadenaFrio(String cadenaFrio) {
        this.cadenaFrio = cadenaFrio;
    }

    public String getDireccionEntrega() {
        return direccionEntrega;
    }

    public void setDireccionEntrega(String direccionEntrega) {
        this.direccionEntrega = direccionEntrega;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    
    
    
    
    
   
    
}
