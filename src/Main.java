/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author karensubia
 */
public class Main {
    public static void main(String[] args){
        Ventana ventana = new Ventana();
        
        ventana.setVisible(true);
        Tablero tablero;
        tablero = new Tablero();
        tablero.imprimir();
        System.out.println();
        
        tablero.colocarReina(0, 0);
        tablero.imprimir();
        System.out.println();
        
        tablero.quitarReina(0, 0);
        tablero.imprimir();
        System.out.println();
        
        
    }
}
