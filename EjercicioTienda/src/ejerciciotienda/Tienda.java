/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejerciciotienda;

/**
 *
 * @author eltro
 */
import javax.swing.JOptionPane;

public class Tienda {

    Producto arrProductos[];
    int ventas[][];
    String dias[] = {"Lun", "Mar", "Mie", "Jue", "Vie", "Sab", "Dom"}; //Puse los nombres acortados porque la tabla quedaba fea
    int sumaDias[] = new int[7];
    int sumaProductos[];
    String yopo;

    public Tienda() {

        int n = Integer.parseInt(JOptionPane.showInputDialog("Cantidad productos"));

        arrProductos = new Producto[n];
        ventas = new int[7][n];
        sumaProductos = new int[n];

        for (int i = 0; i < arrProductos.length; i++) { //Profe llevo 2 horas intentando hacer el random y explota la maquina, preferi hacerlo normal

            String nombre = JOptionPane.showInputDialog("Nombre producto");

            arrProductos[i] = new Producto(nombre, 0);

            for (int d = 0; d < dias.length; d++) {

                int cantidad = Integer.parseInt(JOptionPane.showInputDialog("Cuanto vendio el " + dias[d] + " de " + arrProductos[i].nombre));

                ventas[d][i] = cantidad;

                arrProductos[i].total += cantidad;

                sumaDias[d] += cantidad;

                sumaProductos[i] += cantidad;

            }
        }

        imprimeTabla();
        diamasventas();
        prodmasvendi();
    }

    public void imprimeTabla() { //Imprime la tabla chueca 

        StringBuilder datos = new StringBuilder();

        datos.append("TABLA DE VENTAS CRACK\n \n");
        datos.append("Dia   ");

        for (int j = 0; j < arrProductos.length; j++) {
            datos.append(arrProductos[j].nombre + "     ");
        }

        datos.append("\n");

        for (int i = 0; i < dias.length; i++) {

            datos.append(dias[i] + "      ");

            for (int j = 0; j < arrProductos.length; j++) {
                datos.append(ventas[i][j] + "        ");
            }

            datos.append("\n");
        }

        JOptionPane.showMessageDialog(null, datos.toString());
    }

    public void diamasventas() { //Este define que dia tuvo mas ventas durante la semana
        int mayorVenta = sumaDias[0];
        String nombreDiaMayor = dias[0];

        for (int i = 1; i < sumaDias.length; i++) {
            if (sumaDias[i] > mayorVenta) {
                mayorVenta = sumaDias[i];
                nombreDiaMayor = dias[i];

            }
        }
        JOptionPane.showMessageDialog(null, "El dia con mas ventas fue " + nombreDiaMayor + " Ya que vendio " + mayorVenta);

    }

    public void prodmasvendi() { //Este define el producto mas vendid
        int mayorVenta = sumaProductos[0];
        String nombreProdMayor = arrProductos[0].nombre;

        for (int i = 1; i < sumaProductos.length; i++) {
            if (sumaProductos[i] > mayorVenta) {
                mayorVenta = sumaProductos[i];
                nombreProdMayor = arrProductos[i].nombre;
            }
        }
        JOptionPane.showMessageDialog(null, "El producto mas vendido es " +  nombreProdMayor);
    }
}