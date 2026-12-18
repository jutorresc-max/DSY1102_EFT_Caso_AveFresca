package com.mycompany.avefresca.dao;

import com.mycompany.avefresca.model.Cliente;
import com.mycompany.avefresca.model.Elaborado;
import com.mycompany.avefresca.model.LoteDespacho;
import com.mycompany.avefresca.model.Pavo;
import com.mycompany.avefresca.model.Pollo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class LoteDespachoDAOMySQL implements LoteDespachoDAO {

    @Override
    public List<LoteDespacho> listarLotes() throws SQLException {
        List<LoteDespacho> lista = new ArrayList<>();
        String sql = "SELECT * FROM LOTE_DESPACHO INNER JOIN CLIENTE ON LOTE_DESPACHO.RUT_CLIENTE = CLIENTE.RUT ORDER BY CODIGO";
        
        Connection conn = null;
        try {
            conn = ConexionBD.getConnection();
            try (PreparedStatement ps=conn.prepareStatement(sql);
                ResultSet rs=ps.executeQuery()) {
                
                while (rs.next()) {
                    Cliente cliente = new Cliente(rs.getString("RUT"),rs.getString("NOMBRE_COMERCIAL"),rs.getString("TELEFONO")
                    );
                    
                    String codigo=rs.getString("CODIGO");
                    double peso=rs.getDouble("PESO_KG");
                    String cadenaFrio=rs.getString("CADENA_FRIO");
                    String direccion=rs.getString("DIRECCION_ENTREGA");
                    String estado=rs.getString("ESTADO");
                    String tipo=rs.getString("TIPO");
                    
                    LoteDespacho lote = null;
                    if("Pollo".equalsIgnoreCase(tipo)) {
                        lote=new Pollo(rs.getString("TIPO_CORTE"),rs.getString("CATEGORIA"), codigo, peso, cadenaFrio, direccion, estado, cliente);
                    } else if ("Pavo".equalsIgnoreCase(tipo)) {
                        lote=new Pavo(rs.getString("PRESENTACION"),rs.getInt("DIAS_DURACION"), codigo, peso, cadenaFrio, direccion, estado, cliente);
                    } else if ("Elaborado".equalsIgnoreCase(tipo)) {
                        lote=new Elaborado(rs.getString("PRODUCTO"), rs.getInt("CANTIDAD_CAJAS"), codigo, peso, cadenaFrio, direccion, estado, cliente);
                    }
                    if (lote!=null) {
                        lista.add(lote);  
                    }
                }
            }   
            } finally {
                ConexionBD.closeConnection(conn);
            }
            return lista;
   
    }

    @Override
    public void insertarLote(LoteDespacho lote) throws SQLException {
        String sql = "INSERT INTO LOTE_DESPACHO (CODIGO, PESO_KG, CADENA_FRIO, DIRECCION_ENTREGA, ESTADO, TIPO, RUT_CLIENTE, TIPO_CORTE, CATEGORIA, PRESENTACION, DIAS_DURACION, PRODUCTO, CANTIDAD_CAJAS) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)";
        
        Connection conn = null;
        try {
            conn=ConexionBD.getConnection();
            try (PreparedStatement ps= conn.prepareStatement(sql)) {
                ps.setString(1,lote.getCodigo());
                ps.setDouble(2, lote.getPesoKg());
                ps.setString(3, lote.getCadenaFrio());
                ps.setString(4, lote.getDireccionEntrega());
                ps.setString(5, lote.getEstado());
                ps.setString(6, lote.getTipoProducto());
                ps.setString(7, lote.getCliente().getRut());
                
                ps.setNull(8, Types.VARCHAR);
                ps.setNull(9, Types.VARCHAR);
                ps.setNull(10, Types.VARCHAR);
                ps.setNull(11, Types.INTEGER);
                ps.setNull(12, Types.VARCHAR);
                ps.setNull(13, Types.INTEGER);
                
                if(lote instanceof Pollo) {
                    Pollo p =(Pollo) lote;
                    ps.setString(8, p.getTipoCorte());
                    ps.setString(9, p.getCategoria());
                } else if (lote instanceof Pavo) {
                    Pavo pa=(Pavo) lote;
                    ps.setString(10, pa.getPresentacion());
                    ps.setInt(11, pa.getDiasDuracion());
                } else if (lote instanceof Elaborado) {
                    Elaborado el=(Elaborado) lote;
                    ps.setString(12, el.getProducto());
                    ps.setInt(13, el.getCantidadCajas());
                }
                
                int filas = ps.executeUpdate();
                if(filas==0) {
                    throw new SQLException("No fue posible guardar el lote!");
                }
                    
            } 
                
        } finally {
            ConexionBD.closeConnection(conn);
        }
    }

    @Override
    public void actualizarLote(LoteDespacho lote) throws SQLException {
        String sql = "UPDATE LOTE_DESPACHO SET PESO_KG = ?, CADENA_FRIO =?, DIRECCION_ENTREGA =?, ESTADO=?, TIPO=?, RUT_CLIENTE=?, TIPO_CORTE=?, CATEGORIA=?, PRESENTACION=?, DIAS_DURACION=?, PRODUCTO=?, CANTIDAD_CAJAS=? WHERE CODIGO =?";
        
        Connection conn=null;
        try {
            conn=ConexionBD.getConnection();
            try (PreparedStatement ps= conn.prepareStatement(sql)) {
                ps.setDouble(1, lote.getPesoKg());
                ps.setString(2, lote.getCadenaFrio());
                ps.setString(3, lote.getDireccionEntrega());
                ps.setString(4, lote.getEstado());
                ps.setString(5, lote.getTipoProducto());
                ps.setString(6, lote.getCliente().getRut());
                
                ps.setNull(7, Types.VARCHAR);
                ps.setNull(8, Types.VARCHAR);
                ps.setNull(9, Types.VARCHAR);
                ps.setNull(10, Types.INTEGER);
                ps.setNull(11, Types.VARCHAR);
                ps.setNull(12, Types.INTEGER);
                
                if(lote instanceof Pollo) {
                    Pollo p =(Pollo) lote;
                    ps.setString(7, p.getTipoCorte());
                    ps.setString(8, p.getCategoria());
                } else if (lote instanceof Pavo) {
                    Pavo pa=(Pavo) lote;
                    ps.setString(9, pa.getPresentacion());
                    ps.setInt(10, pa.getDiasDuracion());
                } else if (lote instanceof Elaborado) {
                    Elaborado el=(Elaborado) lote;
                    ps.setString(11, el.getProducto());
                    ps.setInt(12, el.getCantidadCajas());
                }
                ps.setString(13, lote.getCodigo());
                
                int filas = ps.executeUpdate();
                if(filas==0) {
                    throw new SQLException("No se encontro el lote!");
                }
            }
        } finally {
            ConexionBD.closeConnection(conn);
        }
    
        
    }

    @Override
    public void eliminarLote(String codigo) throws SQLException {
        String sql = "DELETE FROM LOTE_DESPACHO WHERE CODIGO =?";
        
        Connection conn=null;
        try {
            conn=ConexionBD.getConnection();
            try(PreparedStatement ps=conn.prepareStatement(sql)) {
                ps.setString(1, codigo);
                
                int filas = ps.executeUpdate();
                if (filas== 0) {
                    throw new SQLException("No se encontro el lote "+codigo+"");
                }
            }
        } finally {
            ConexionBD.closeConnection(conn);
        }
    }

    @Override
    public List<Cliente> listarClientes() throws SQLException {
        List<Cliente>lista = new ArrayList<>();
        String sql="SELECT RUT, NOMBRE_COMERCIAL, TELEFONO FROM CLIENTE ORDER BY NOMBRE_COMERCIAL";
        
        Connection conn=null;
        try {
            conn=ConexionBD.getConnection();
            try(PreparedStatement ps= conn.prepareStatement(sql);
                ResultSet rs=ps.executeQuery()) {
                
                while (rs.next()) {
                    Cliente c=new Cliente(
                            rs.getString("RUT"),
                            rs.getString("NOMBRE_COMERCIAL"),
                            rs.getString("TELEFONO")
                    );
                    lista.add(c);
                    
                }
            }    
        } finally {
            ConexionBD.closeConnection(conn);
        }
        return lista;
    }

    @Override
    public void insertarCliente(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO CLIENTE (RUT, NOMBRE_COMERCIAL, TELEFONO) VALUES (?,?,?)";
        Connection conn=null;
        try {
            conn=ConexionBD.getConnection();
            try(PreparedStatement ps=conn.prepareStatement(sql)) {
                ps.setString(1, cliente.getRut());
                ps.setString(2, cliente.getNombreComercial());
                ps.setString(3, cliente.getTelefono());
                
                int filas=ps.executeUpdate();
                if(filas==0) {
                    throw new SQLException("No se pudo registrar cliente");
                }
            }
            
        } finally {
            ConexionBD.closeConnection(conn);
        }
    }
    
    
    
    
}
