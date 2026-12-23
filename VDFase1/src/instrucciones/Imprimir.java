/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolo.Arbol;
import simbolo.TablaSimbolo;
import simbolo.Tipo;
import simbolo.TipoDato;

/**
 *
 * @author compu
 */
public class Imprimir extends Instruccion{
    private Instruccion expresion;

    public Imprimir(Instruccion expresion, int linea, int columna) {
        super(new Tipo(TipoDato.VOID), linea, columna);
        this.expresion = expresion;
    }
    
    @Override
    public Object interpretar(Arbol arbol, TablaSimbolo tabla){
        var resultado=this.expresion.interpretar(arbol,tabla);
        
        if(resultado instanceof Errores){
            return resultado;
        }
        
        arbol.Print(resultado.toString());
        return null;
    }
    
    @Override
    public String generarast(Arbol arbol, String anterior) {
        String nodo = arbol.getContador();
        String res = nodo + " [label=\"IMPRIMIR\"];\n"
                   + anterior + " -> " + nodo + ";\n";
        res += this.expresion.generarast(arbol, nodo);
        return res;
    }
    
    
    
    
}
