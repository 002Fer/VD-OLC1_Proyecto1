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
public class If extends Instruccion{
    /*if (condicion){
        //intrucciones
    }else{
     
    //instrucciones
    }
    */
    
    private Instruccion condicion;
    private LinkedList<Instruccion> instruccionesIf;
    private LinkedList<Instruccion> instruccionesElse;
    
    
    public If(Instruccion condicion, LinkedList<Instruccion> instruccionesIf,  int linea, int columna) {
        super(new Tipo(TipoDato.VOID), linea, columna);
        this.condicion = condicion;
        this.instruccionesIf = instruccionesIf;
        this.instruccionesElse = null;
    }

    public If(Instruccion condicion, LinkedList<Instruccion> instruccionesIf, LinkedList<Instruccion> instruccionesElse, int linea, int columna) {
        super(new Tipo(TipoDato.VOID), linea, columna);
        this.condicion = condicion;
        this.instruccionesIf = instruccionesIf;
        this.instruccionesElse = instruccionesElse;
    }
    
    @Override
    public Object interpretar(Arbol arbol, TablaSimbolo tabla){
        var cond_if=this.condicion.interpretar(arbol, tabla);
        if(cond_if instanceof Errores){
            return cond_if;
        }
        if(this.condicion.tipo.getTipo() !=TipoDato.BOOLEANO){
            return new Errores("semantico", "la condicion debe ser un bool", this.linea, this.columna);
        }
    
        
        
        if( (boolean)cond_if){
            if(this.instruccionesIf != null){
                var entornoIf=new TablaSimbolo(tabla);
                
                for(var i:this.instruccionesIf){
                    if(i ==null) continue;
                    var resultadoIf= i.interpretar(arbol, entornoIf);
                    
                    if(resultadoIf instanceof Errores ){
                        return resultadoIf;
                    }
                }
                
                
                
                
            }
        }else{
            
            if(this.instruccionesElse != null){
                var entornoElse=new TablaSimbolo(tabla);
                
                for(var j: this.instruccionesElse){
                    if(j== null) continue;
                    var resultadoElse=j.interpretar(arbol, entornoElse);
                    
                    if(resultadoElse instanceof Errores){
                        return resultadoElse;
                    }
                    
                }
                
            }
            
        }
        
        return null;
 
    }
 
}
