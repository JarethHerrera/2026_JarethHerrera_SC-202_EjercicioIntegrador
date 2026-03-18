/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciotienda;

/**
 *
 * @author eltro
 */
public class Producto {
    
    public String nombre;
    public int total;

    public Producto(String nombre, int total) {
        this.nombre = nombre;
        this.total = total;
    }
//Setter y geter todavia no entiendo bien el funcionamiento, pero ahi estan
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }


}
    

