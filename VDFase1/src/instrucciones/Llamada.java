/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import java.util.LinkedList;
import simbolo.Arbol;
import simbolo.Simbolo;
import simbolo.TablaSimbolo;
import simbolo.Tipo;
import simbolo.TipoDato;

/**
 *
 * @author compu
 */
public class Llamada extends Instruccion{
    private String id;
    private LinkedList<Instruccion> parametros;

    public Llamada(String id, LinkedList<Instruccion> parametros, int linea, int columna) {
        super(new Tipo(TipoDato.VOID), linea, columna);
        this.id = id;
        this.parametros = parametros;
    }
    
    @Override
    public Object interpretar(Arbol arbol, TablaSimbolo tabla) {
        //1 BUSCAR SI EXISTE LA FUNCION - metodo/funcion
        var busqueda =arbol.getFuncion(this.id);
        if(busqueda == null){
            return new Errores("semnatico", "la funcion no existe", this.linea, this.columna);
        }
        
        //2 validar si es un metodo o funcion
        if(!(busqueda instanceof Metodo metodo)){
            return new Errores("semnatico", "no es una funcion", this.linea, this.columna);
        }
        
        //3 validar la cantidad de parametros // num instancia==num metodo
        
        if(this.parametros.size() != metodo.parametros.size()){
            return new Errores("semnatico", "cantidad de parametros incorrecta", this.linea, this.columna);
        }
        
        var TablaNueva= new TablaSimbolo(arbol.getTablaGlobal());
        
        for(int i =0; i<this.parametros.size(); i++)
        {
            //posicion del parametro
            var paramDef= metodo.parametros.get(i);
            //id
            String paramId= (String) paramDef.get("id");
            
            //tipo
            Tipo paramTipo=(Tipo) paramDef.get("tipo");
            
            
            //donde esta el nuevo argumento
            var argExpr=this.parametros.get(i);
            
            //nuevo valor
            var argVal=argExpr.interpretar(arbol, tabla);
            
            if (argVal instanceof Errores) {
                return argVal;
            }
            
            //validar que el tipo en la llamada sea igual al que esta en el metodo
            if(argExpr.tipo.getTipo() != paramTipo.getTipo()){
                return new Errores("semantico", "tipo de paramatro incorrecto para el id del metodo", this.linea, this.columna);
            }
            
            
            if (!TablaNueva.setVariable(new Simbolo(paramTipo, paramId, argVal))) {
                return new Errores("SEMANTICO", "Parametro duplicado: '" + paramId + "'", this.linea, this.columna);
            }
            
             
            
        }
        var resultadoMetodo=metodo.interpretar(arbol, TablaNueva);
        if(resultadoMetodo instanceof Errores){
        return resultadoMetodo;
    }
        return null;
     
    }

    
    
    
}

/*

string Nombre = "Ana";
int Edad = 20;

void ActualizarDatos(string nuevoNombre, int nuevaEdad) {
    Nombre = nuevoNombre;
    Edad = nuevaEdad;
}

void Mostrar() {
    Console.Writeline(Nombre);
    Console.Writeline(Edad);
    if (Edad > 18) {
        Console.Writeline("Mayor de edad");
    } else {
        Console.Writeline("Menor de edad");
    }
}

void mostrar() {
    Console.Writeline("Soy otro metodo porque empiezo con minuscula");
}

Mostrar();
ActualizarDatos("Carlos", 15);
Mostrar();
mostrar();
*/