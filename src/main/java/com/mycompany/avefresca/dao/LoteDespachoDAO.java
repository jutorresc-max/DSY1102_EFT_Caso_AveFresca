package com.mycompany.avefresca.dao;

import com.mycompany.avefresca.model.Cliente;
import com.mycompany.avefresca.model.LoteDespacho;
import java.sql.SQLException;
import java.util.List;

public interface LoteDespachoDAO {
    List<LoteDespacho> listarLotes()throws SQLException;
    void insertarLote(LoteDespacho lote) throws SQLException;
    void actualizarLote(LoteDespacho lote) throws SQLException;
    void eliminarLote(String codigo) throws SQLException;
    
    List<Cliente> listarClientes() throws SQLException;
    void insertarCliente(Cliente cliente) throws SQLException;
    
    
}
