/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package instrucciones;

import abstracto.Instruccion;
import simbolo.Arbol;
import simbolo.TablaSimbolo;
import simbolo.Tipo;
import simbolo.TipoDato;

/**
 *
 * @author compu
 */
public class Break extends Instruccion{

    public Break( int linea, int columna) {
        super(new Tipo(TipoDato.VOID), linea, columna);
    }
    
    @Override
    public Object interpretar(Arbol arbol, TablaSimbolo tabla){
        return this;
    }
    
}
