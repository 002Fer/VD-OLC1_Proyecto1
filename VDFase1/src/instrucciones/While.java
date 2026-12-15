/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import java.util.LinkedList;
import simbolo.Arbol;
import simbolo.TablaSimbolo;
import simbolo.Tipo;
import simbolo.TipoDato;

/**
 *
 * @author compu
 */
public class While extends Instruccion{
    /* while(condicion){
        
        //instrucciones
    }
    
    */
    
    private Instruccion condicional;
    private LinkedList<Instruccion> instruccionesWhile;

    public While(Instruccion condicional, LinkedList<Instruccion> instruccionesWhile, int linea, int columna) {
        super(new Tipo(TipoDato.VOID), linea, columna);
        this.condicional = condicional;
        this.instruccionesWhile = instruccionesWhile;
    }
    
    @Override
    public Object interpretar(Arbol arbol, TablaSimbolo tabla){
        
        while(true){
            var condicion=this.condicional.interpretar(arbol, tabla);
            
            boolean hacerBreak = false;
            if(condicion instanceof Errores){
                return condicion;
            }
            
            if(this.condicional.tipo.getTipo() != TipoDato.BOOLEANO){
                return new Errores("semnatico", "la condicion debe de ser bool", this.linea, this. columna);
            }
            if(!(boolean) condicion) {
                break;
            }
            
            var entornoWhile= new TablaSimbolo(tabla);
            
            for (var i : this.instruccionesWhile) {
            if (i == null) continue;

            var resultadoWhile = i.interpretar(arbol, entornoWhile);
            if (resultadoWhile instanceof Errores) {
                return resultadoWhile;
            }
            if (resultadoWhile instanceof Break) {
                hacerBreak = true;
                break;
            }
        }
        if (hacerBreak) {
            break;
        }
            
        }
        return null;
        
        
    }
    
    
    
    
    
}
