/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
public class Main {
    public static void main(String[] args) {
        MateriaPrima algodon = new MateriaPrima(409, "Algodón Orgánico");
        MateriaPrima poliester = new MateriaPrima(293, "Poliester");

        Producto camiseta = new Producto(1, "Vestido", 200, 1000.50);

        DetalleDeProducto detalle1 = new DetalleDeProducto(4, algodon);
        DetalleDeProducto detalle2 = new DetalleDeProducto(5, poliester); 

        camiseta.agregarDetalles(detalle1);
        camiseta.agregarDetalles(detalle2);

        System.out.println("Producto: " + camiseta.getNombre() + " | Cantidad Fabricada: " + camiseta.getCantidadFabricada()+" | Costo total: $" + camiseta.getCostoFabricacion());
        System.out.println("Materias primas utilizadas:");
        for (DetalleDeProducto det : camiseta.getDetalles()) {
            System.out.println("- " + det.getMateriaPrima().getNombre() + " (Cantidad: " + det.getCantidadUsada() + ")");
        }
    }
}
