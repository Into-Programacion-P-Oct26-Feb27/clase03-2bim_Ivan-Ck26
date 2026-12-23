/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete01;

/**
 *
 * @author reroes
 */
public class Ejemplo021 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Creación de arreglo bidimensionales
        String cadenaFinal = "";
        // forma 1: 3 filas x 4 columnas (inicializadas en 0)
        int[][] arreglo1 = new int[3][4];

        // Asignación manual en posiciones específicas
        arreglo1[0][2] = 1000;
        arreglo1[1][0] = 250;
        arreglo1[2][3] = 999;

        // Llenar el resto (o sobrescribir todo) con un patrón usando bucles anidados
        for (int fila = 0; fila < arreglo1.length; fila++) {
            for (int col = 0; col < arreglo1[fila].length; col++) {
                if (arreglo1[fila][col] == 0) {
                    arreglo1[fila][col] = (fila + 1) * 10 + (col + 1);
                }

                cadenaFinal = String.format("%sfila[%d] columna[%d] = %d\n",
                        cadenaFinal, fila, col, arreglo1[fila][col]);
            }
        }

        System.out.printf("%s\n", cadenaFinal);
    }

}
