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
        return "Pavo";
    }

    @Override
    public String getDetalleEspecifico() {
        return presentacion +"(" +diasDuracion+ " dias)";
    }

    @Override
    public double calcularValorTotal() {
        double total=getPesoKg()*4000;
        if ("Trozado".equalsIgnoreCase(presentacion)) {
            total+=10000;
        }
        return total;
    }

    @Override
    public String generarEtiqueta() {
        return "PAVO" +super.generarEtiqueta() + " | "+presentacion+" | Duracion "+diasDuracion+ "dias";
    }
    
    
    
    
    
}
