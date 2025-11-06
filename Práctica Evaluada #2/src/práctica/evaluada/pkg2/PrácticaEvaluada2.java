/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package práctica.evaluada.pkg2;
import javax.swing.JOptionPane;

/**
 *
 * @author hviqu
 */
public class PrácticaEvaluada2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        
        // Tienda de Barrotes
        
        // Variable de los días que son 7
        int dias = 7;
        
        
        // Declarar el arreglo de los Dias y llenarlo
        String arregloDias[] = new String[dias];
        llenarArregloDias(arregloDias);
        
        // Saber cuantos productos vende la tienda y cuales son esos productos
        int productosTienda = Integer.parseInt(JOptionPane.showInputDialog("Digite la cantidad de productos que vende la tienda")); 
        String nombreProductos[] = new String[productosTienda];
        llenarArregloProductos(nombreProductos, productosTienda);
        
        // Se crea el arreglo de Ventas para guardar los datos ahí
        int arregloVentas[][] = new int[dias][productosTienda];
        llenarCantidadVentasPorProducto(arregloVentas, nombreProductos, dias, productosTienda);
        
        // Mostrar resultado
        mostrarVentas(arregloVentas, nombreProductos, arregloDias, dias, productosTienda);
    }
    
    public static void llenarArregloDias(String[] arreglo){
        arreglo[0] = "Lunes";
        arreglo[1] = "Martes";
        arreglo[2] = "Miercoles";
        arreglo[3] = "Jueves";
        arreglo[4] = "Viernes";
        arreglo[5] = "Sabado";
        arreglo[6] = "Domingo";

    }
    
    public static void llenarArregloProductos(String[] arreglo, int tamano){
        for(int i = 0; i < tamano; i++){
            arreglo[i] = JOptionPane.showInputDialog("Digite el nombre del producto #" + (i + 1) + ":");
        }
    }
    
    public static void llenarCantidadVentasPorProducto(int[][] arreglo, String[] arregloProductos, int dias, int productos){
        
        for(int i = 0; i < dias; i++){
            int contadorIndice = 0;
            for(int j = 0; j < productos; j++){
                arreglo[i][j] = Integer.parseInt(JOptionPane.showInputDialog("Ingrese cuantos productos de " + arregloProductos[contadorIndice] + " se vendieron: \n"));
                contadorIndice++;
            }
        }
    }
    
    public static void mostrarVentas(int[][] arreglo,String[] nombreProductos, String[] arregloDias, int dias, int productos){
        String resultado = "";
        int contadorDias = 0;
        
        for(int i = 0; i < dias; i++){
            int contadorIndice = 0;
            resultado += "Ventas del " + arregloDias[contadorDias] + ":" + "\n\n";
            
            for(int j = 0; j < productos; j++){
                if( j == (productos - 1)){
                    resultado += nombreProductos[contadorIndice] + ": " + arreglo[i][j];
                    contadorIndice++;
                }else{
                    resultado += nombreProductos[contadorIndice] + ": " + arreglo[i][j] + "\n";
                    contadorIndice++;
                    
                }
                
            }
            
            contadorDias++;
            JOptionPane.showMessageDialog(null, resultado);
            resultado = "";
        }
        
        // No me di cuenta que tenía que ser mostrando total de ventas en cantidades totales, es decir que el total de arroz, total de azucar
        // etc... Yo sé hacerlo pero no vi eso en el enunciado, entonces por eso fue que hasta las 8:52 me di cuenta y ya no me da tiempo
        // Pensé que era que había que mostrar las ventas de cada día
    }
}
