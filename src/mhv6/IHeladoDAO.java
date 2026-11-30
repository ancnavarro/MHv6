/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mhv6;

public interface IHeladoDAO {
    
    void mostrarCatalogo() throws Exception;
    
    Helado buscarPorPosicion(String pos) throws Exception;
    
    void actualizarStock(String pos, int nuevoStock) throws Exception;
    
    void insertarVenta(Helado h) throws Exception;
    
    double obtenerTotalVentas() throws Exception;
}
