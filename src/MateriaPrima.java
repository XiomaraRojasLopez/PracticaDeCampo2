/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
public class MateriaPrima {
    private int idmateriaPrima;
    private String nombre;
    
    public MateriaPrima(int idmateriaPrima, String nombre){
        this.idmateriaPrima=idmateriaPrima;
        this.nombre=nombre;
    }
    
    public int getIdmateriaPrima(){
        return idmateriaPrima;
    }
    public void setIdmateriaPrima(int idmateriaPrima){
        this.idmateriaPrima=idmateriaPrima;
    }
    
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
}
