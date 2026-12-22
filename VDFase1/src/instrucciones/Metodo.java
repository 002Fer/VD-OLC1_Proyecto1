/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import java.util.HashMap;
import java.util.LinkedList;
import simbolo.Arbol;
import simbolo.TablaSimbolo;
import simbolo.Tipo;

/**
 *
 * @author compu
 */
//[(id,valor),(id,valor)]
public class Metodo extends Instruccion{
    public String id;
    public LinkedList<HashMap<String, Object>> parametros;
    public LinkedList<Instruccion> instrucciones;

    public Metodo(String id, LinkedList<HashMap<String, Object>> parametros, LinkedList<Instruccion> instrucciones, Tipo tipo, int linea, int columna) {
        super(tipo, linea, columna);
        this.id = id;
        this.parametros = parametros;
        this.instrucciones = instrucciones;
    }
    
    @Override
    public Object interpretar(Arbol arbol, TablaSimbolo tabla){
        if (this.instrucciones != null){
            for(var i: this.instrucciones){
                if(i ==null) continue;
                var resultado_metodo= i.interpretar(arbol, tabla);
                if(resultado_metodo instanceof Errores){
                    return resultado_metodo;
                }
            }
        }
        return null;
    }
    
    
    
}
