/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package expresiones;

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
public class AccesoVar extends Instruccion{
    //Console.Writelien(id)
    
    private String id;

    public AccesoVar(String id, int linea, int columna) {
        super(new Tipo(TipoDato.VOID), linea, columna);
        this.id = id;
    }
    @Override
    public Object interpretar(Arbol arbol, TablaSimbolo tabla) {
        //traer la variable
        var valor=tabla.getVariable(id);
        if(valor ==null){
           return new Errores ("semantico", "la variable no existe", this.linea, this.columna);
        }
        
        this.tipo.setTipo(valor.getTipo().getTipo());
        return valor.getValor();
    }
    
    @Override
    public String generarast(Arbol arbol, String anterior){
        String nodo =arbol.getContador();
        return nodo + " [label=\"ID: " + this.id + "\"];\n"
             + anterior + " -> " + nodo + ";\n";
    }
    
    
    
    
}
