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
public class Switch extends Instruccion {
    /*
    switch (<"1">) {
    case 1:
    // Sentencias
    console.writeline
    int a =10;
    int b=15;
    int resul= a+b;
    console.writlene("el resultado es: "+resul);
    
    break;
    case valor2:
    // Sentencias
    break;
    default:
    // Sentencias
    break;
   }
    */
    
    public static class Caso {
        public Instruccion expresion;
        public LinkedList<Instruccion> instrucciones;

        public Caso(Instruccion expresion, LinkedList<Instruccion> instrucciones) {
            this.expresion = expresion;
            this.instrucciones = instrucciones;
        }
    }
    
    private Instruccion expresion;
    private LinkedList<Caso> listaCasos;
    private LinkedList<Instruccion>instruccionDefault;

    public Switch(Instruccion expresion, LinkedList<Caso> listaCasos, LinkedList<Instruccion> instruccionDefault,int linea, int columna) {
        super(new Tipo(TipoDato.VOID), linea, columna);
        this.expresion = expresion;
        this.listaCasos = listaCasos;
        this.instruccionDefault = instruccionDefault;
    }
    
    @Override
    public Object interpretar(Arbol arbol, TablaSimbolo tabla) {
        var valSwitch =this.expresion.interpretar(arbol, tabla);
        
        if(valSwitch instanceof Errores){
            return valSwitch;
        }
        var entornoSwitch =new TablaSimbolo(tabla);
        boolean coincidio=false;
        
        //validamos que no hayan casos
        if (this.listaCasos != null) {
            
            //leer cada caso
            for (var caso : this.listaCasos) {
                if (!coincidio) {
                    var valCase = caso.expresion.interpretar(arbol, tabla);
                    if (valCase instanceof Errores) {
                        return valCase;
                    }
                    
                    //validamos el tipo que viene en el switch y el tipo que esta en el caso
                    if (this.expresion.tipo.getTipo() != caso.expresion.tipo.getTipo()) {
                        return new Errores("SEMANTICO", "Tipo incompatible en case", caso.expresion.linea, caso.expresion.columna);
                    }
                    
                    //cambiamos el estado a que si coincidio con el valor del caso
                    if (valSwitch.equals(valCase)) {
                        coincidio = true;
                    }
                }

                if (coincidio && caso.instrucciones != null) {
                    //validamos todas las intrucciones del caso
                    for (var i : caso.instrucciones) {
                        if (i == null) continue;
                        var res = i.interpretar(arbol, entornoSwitch);
                        if (res instanceof Errores) {
                            return res;
                        }
                        if (res instanceof Break) {
                            return null;
                        }
                    }
                }
            }
        }
        
        if (this.instruccionDefault != null) {
            for (var i : this.instruccionDefault) {
                if (i == null) continue;
                var res = i.interpretar(arbol, entornoSwitch);
                if (res instanceof Errores) {
                    return res;
                }
                if (res instanceof Break) {
                    return null;
                }
            }
        }
                
        return null;
                
    }

    
}
