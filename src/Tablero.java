/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author karensubia
 */
public class Tablero {

    private final int[][] tablero = new int[8][8];

    public void colocarReina(int fila, int columna) {
        tablero[fila][columna] = 1;
    }

    public void quitarReina(int fila, int columna) {
        tablero[fila][columna] = 0;
    }

    public int obtenerCasilla(int fila, int columna) {
        return tablero[fila][columna];
    }

    public boolean esSeguro(int fila, int columna) {

        // Revisar la fila hacia la izquierda
        for (int j = 0; j < columna; j++) {
            if (tablero[fila][j] == 1) {
                return false;
            }
        }

        // Revisar diagonal superior izquierda
        for (int i = fila - 1, j = columna - 1; i >= 0 && j >= 0; i--, j--) {
            if (tablero[i][j] == 1) {
                return false;
            }
        }

        // Revisar diagonal inferior izquierda
        for (int i = fila + 1, j = columna - 1; i < tablero.length && j >= 0; i++, j--) {
            if (tablero[i][j] == 1) {
                return false;
            }
        }

        return true;
    }

    public void limpiar() {

        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                tablero[i][j] = 0;
            }

        }
    }
    
    public int[][] copiarTablero(){
        int[][] copia = new int[8][8];
        
        for(int i = 0; i < tablero.length; i++){
            for(int j = 0; j < tablero[i].length; j++){
                copia[i][j] = tablero[i][j];
            }
        } 
        return copia;
    }
    
    public void imprimir() {

        for (int i = 0; i < tablero.length; i++) {

            for (int j = 0; j < tablero[i].length; j++) {

                if (tablero[i][j] == 1) {
                    System.out.print("Q ");
                } else {
                    System.out.print(". ");
                }

            }

            System.out.println();
        }
    }

}
