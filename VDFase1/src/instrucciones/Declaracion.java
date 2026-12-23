/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package instrucciones;

import abstracto.Instruccion;
import excepciones.Errores;
import simbolo.Arbol;
import simbolo.Simbolo;
import simbolo.TablaSimbolo;
import simbolo.Tipo;

/**
 *
 * @author compu
 */
public class Declaracion extends Instruccion{
    //tipo id = expresion/valor
    private String id;
    private Instruccion valor;

    public Declaracion(String id, Instruccion valor, Tipo tipo, int linea, int columna) {
        super(tipo, linea, columna);
        this.id = id;
        this.valor = valor;
    }
    @Override
    public Object interpretar(Arbol arbol, TablaSimbolo tabla){
        Object valor = null;
        if(this.valor!= null){
            valor= this.valor.interpretar(arbol, tabla);
            if( valor instanceof Errores){
                return valor;
            }
            //validar tipo
            if(this.valor.tipo.getTipo() !=this.tipo.getTipo()){
                return new Errores("semantico", "los tipos no son iguales", this.linea, this.columna);
            }
            
        }
        else{
            //valores por defecto
           
        }
        
        Simbolo s=new Simbolo(this.tipo, this.id,valor);
        
        boolean creacionVar=tabla.setVariable(s);
        
        if(!creacionVar){
            return new Errores("semantico", "la variable ya existe", this.linea, this.columna);            
        }
        
        
        return null;
    }
    @Override
    public String generarast(Arbol arbol, String anterior) {
        String nodo = arbol.getContador();
        String nodoTipo = arbol.getContador();
        String nodoId = arbol.getContador();

        StringBuilder res = new StringBuilder();
        res.append(nodo).append(" [label=\"DECLARACION\"];\n");
        res.append(anterior).append(" -> ").append(nodo).append(";\n");

        res.append(nodoTipo).append(" [label=\"").append(this.tipo.getTipo()).append("\"];\n");
        res.append(nodo).append(" -> ").append(nodoTipo).append(";\n");

        res.append(nodoId).append(" [label=\"").append(this.id).append("\"];\n");
        res.append(nodo).append(" -> ").append(nodoId).append(";\n");

        if (this.valor != null) {
            res.append(this.valor.generarast(arbol, nodo));
        }

        return res.toString();
    }
    
    
    
}
