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
public class Asignacion extends Instruccion {
    //id = expresion/valor 
    
    private String id;
    private Instruccion valor;

    public Asignacion(String id, Instruccion valor, int linea, int columna) {
        super(new Tipo(TipoDato.VOID), linea, columna);
        this.id = id;
        this.valor = valor;
    }
    
    @Override
    public Object interpretar (Arbol arbol, TablaSimbolo tabla){
        //VALIDAR EXISTENCIA DE LA VARIABLE
        
        //VALIDAR MUTABILIDAD
         var variable=tabla.getVariable(id);
         if(variable== null){
             return new Errores("semantico", "la variable no existe",this.linea, this.columna);
         }
         
         //interpretar el valor que le vamos a asignar
         var newValor=this.valor.interpretar(arbol, tabla);
         if(newValor instanceof Errores){
             return newValor;
         }
         
         //validar tipos 
         if(variable.getTipo().getTipo() != this.valor.tipo.getTipo()){
             return new Errores("semantico", "no es el mismo tipo en la asignaicon", this.linea, this.columna);
         }
         
         variable.setValor(newValor);
         return null;
    }
    
    
}
