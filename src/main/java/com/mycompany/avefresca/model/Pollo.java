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
        return "Pollo";
    }

    @Override
    public String getDetalleEspecifico() {
        return tipoCorte + " - " + categoria;
    }

    @Override
    public double calcularValorTotal() {
        double total=getPesoKg()*2500;
        if ("Premium".equalsIgnoreCase(categoria)) {
            total+=6000;
        }
        return total;
    }

    @Override
    public String generarEtiqueta() {
        return "POLLO " +super.generarEtiqueta() + "| Corte: " +tipoCorte+ " ("+categoria+")";
    }    
}
