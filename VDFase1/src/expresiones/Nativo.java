/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package expresiones;

import abstracto.Instruccion;
import simbolo.Arbol;
import simbolo.TablaSimbolo;
import simbolo.Tipo;

/**
 *
 * @author compu
 */
public class Nativo extends Instruccion {
    public Object valor;
    
    public Nativo(Object valor, Tipo tipo, int linea, int col) {
        super(tipo, linea, col);
        this.valor = valor;
    }

    
    public Object interpretar(Arbol arbol, TablaSimbolo tabla){
        return this.valor;
    }
    
    @Override
    public String generarast(Arbol arbol, String anterior){
        String nodo=arbol.getContador();
        String texto=String.valueOf(this.valor).replace("\"", "\\\"");
        return nodo + " [label=\"" + texto + "\"];\n"
             + anterior + " -> " + nodo + ";\n";
                
    }
}
