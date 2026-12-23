/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package abstracto;

import simbolo.Arbol;
import simbolo.TablaSimbolo;
import simbolo.Tipo;

/**
 *
 * @author compu
 */
public  abstract class Instruccion {
    public Tipo tipo;
    public int linea;
    public int columna;

    public Instruccion(Tipo tipo, int linea, int columna) {
        this.tipo = tipo;
        this.linea = linea;
        this.columna = columna;
    }
    
     public abstract Object interpretar(Arbol arbol, TablaSimbolo tabla);
     
     
     public String generarast(Arbol arbol, String anterior){
         String nodo = arbol.getContador();
          return nodo + " [label=\"" + this.getClass().getSimpleName() + "\"];\n"
         + anterior + " -> " + nodo + ";\n";
          
          /*
          n1 [label="Metodo"];
          n0 -> n1;
          */
     }
           
}
