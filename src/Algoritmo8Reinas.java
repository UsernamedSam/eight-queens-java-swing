/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.ArrayList;
/**
 *
 * @author karensubia
 */
public class Algoritmo8Reinas {

    private final Tablero tablero;
    private final ArrayList<int[][]> soluciones = new ArrayList<>();

    public Algoritmo8Reinas(Tablero tablero) {
        this.tablero = tablero;
    }

    private void resolver(int columna) {

        // Caso base: ya se colocaron las 8 reinas
        if (columna == 8) {
            soluciones.add(tablero.copiarTablero());
            return;
        }

        // Recorrer todas las filas de la columna actual
        for (int fila = 0; fila < 8; fila++) { 
            if(tablero.esSeguro(fila, columna)){
                tablero.colocarReina(fila, columna);
                resolver(columna + 1);
                tablero.quitarReina(fila, columna);
                
                }
        }
    }
    
    public int[][] obtenerSolucion(int indice){
        return soluciones.get(indice);
    }
    
    public int cantidadSoluciones(){
        return soluciones.size();
    }
    
    public void resolverTodas() {
        soluciones.clear();
        tablero.limpiar();
        resolver(0);

    }

}
