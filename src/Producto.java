/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author USER
 */
public class Producto {
    private int idproducto;
    private String nombre;
    private int cantidadFabricada;
    private double costoFabricacion;
    private List<DetalleDeProducto> detalles;
    
    public Producto(int idproducto, String nombre,int cantidadFabricada,double costoFabricacion){
        this.idproducto=idproducto;
        this.nombre=nombre;
        this.cantidadFabricada=cantidadFabricada;
        this.costoFabricacion=costoFabricacion;
        this.detalles = new ArrayList<>();
    }
    
    public int getIdproducto(){
        return idproducto;
    }
    public void setIdproducto(int idproducto){
        this.idproducto=idproducto;
    }
    
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    
    public int getCantidadFabricada(){
        return cantidadFabricada;
    }
    public void setCantidadFabricada(int cantidadFabricada){
        this.cantidadFabricada=cantidadFabricada;
    } 
    
    public double getCostoFabricacion(){
        return costoFabricacion;
    }
    public void setCostoFabricacion(double costoFabricacion){
        this.costoFabricacion=costoFabricacion;
    } 
    
    public List<DetalleDeProducto> getDetalles() {
        return detalles;
    }
    public void agregarDetalles(DetalleDeProducto d) { 
        detalles.add(d); 
    }
}
