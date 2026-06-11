/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
public class DetalleDeProducto {
    private int cantidadUsada;
    private MateriaPrima materiaPrima;
    
    public DetalleDeProducto(int cantidadUsada, MateriaPrima materiaPrima){
        this.cantidadUsada=cantidadUsada;
        this.materiaPrima=materiaPrima;
    }
    
    public int getCantidadUsada(){
        return cantidadUsada;
    }
    public void setCantidadUsada(int cantidadUsada){
        this.cantidadUsada=cantidadUsada;
    }
    
    public MateriaPrima getMateriaPrima() {
        return materiaPrima; 
    }
    public void setMateriaPrima(MateriaPrima materiaPrima){
        this.materiaPrima=materiaPrima;
    }
}
