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
public class Aritmeticas extends Instruccion {
    private Instruccion operador1;
    private Instruccion operador2;
    private OperadoresAritmeticos operacion;
    private Instruccion opUnico;

    public Aritmeticas(Instruccion opUnico, OperadoresAritmeticos operacion, int linea, int columna) {
        super(new Tipo(TipoDato.ENTERO), linea, columna);
        this.opUnico = opUnico;
        this.operacion = operacion;
        
    }

    
    
    public Aritmeticas(Instruccion operador1, Instruccion operador2, OperadoresAritmeticos operacion, int linea, int columna) {
        super(new Tipo(TipoDato.ENTERO), linea, columna);
        this.operador1 = operador1;
        this.operador2 = operador2;
        this.operacion = operacion;

        
        
    }

    @Override
    public Object interpretar(Arbol arbol, TablaSimbolo tabla) {
            Object opIzq = null, opDer = null, unico=null;

            if(this.opUnico != null){
                unico= this.opUnico.interpretar(arbol, tabla);
                if( unico instanceof  Errores){
                    return unico;
                }
            }else {
                opIzq = this.operador1.interpretar(arbol, tabla);
                if (opIzq instanceof Errores) {
                    return opIzq;
                }
                opDer = this.operador2.interpretar(arbol, tabla);
                if (opDer instanceof Errores) {
                    return opDer;
            }
            }
            
        

        return switch (operacion) {
            case SUMA ->
                this.suma(opIzq, opDer);

            case RESTA ->
                this.resta(opIzq, opDer);
            
            case NEGACION ->
                this.negacion(unico);
                            
            default ->
                new Errores("SEMANTICO", "Operador invalido", this.linea, this.columna);
        };
    }

    public Object suma(Object op1, Object op2) {
        var tipo1 = this.operador1.tipo.getTipo();
        var tipo2 = this.operador2.tipo.getTipo();

        switch (tipo1) {
            case TipoDato.ENTERO -> {
                switch (tipo2) {
                    case TipoDato.ENTERO -> {
                        this.tipo.setTipo(TipoDato.ENTERO);
                        return (int) op1 + (int) op2;
                    }
                    case TipoDato.DECIMAL -> {
                        this.tipo.setTipo(TipoDato.DECIMAL);
                        return (int) op1 + (double) op2;
                    }

                    
                    default -> {
                        return new Errores("SEMANTICO", "Suma erronea", this.linea, this.columna);
                    }
                }
            }
            case TipoDato.DECIMAL -> {
                switch (tipo2) {
                    case TipoDato.ENTERO -> {
                        this.tipo.setTipo(TipoDato.DECIMAL);
                        return (double) op1 + (int) op2;
                    }
                    case TipoDato.DECIMAL -> {
                        this.tipo.setTipo(TipoDato.DECIMAL);
                        return (double) op1 + (double) op2;
                    }

                    default -> {
                        return new Errores("SEMANTICO", "Suma erronea", this.linea, this.columna);
                    }
                }
            }



            default -> {
                return new Errores("SEMANTICO", "Suma erronea", this.linea, this.columna);

            }
        }
    }
        public Object resta(Object op1, Object op2) {
        var tipo1 = this.operador1.tipo.getTipo();
        var tipo2 = this.operador2.tipo.getTipo();
        
        switch (tipo1){
            case TipoDato.ENTERO->{
                switch (tipo2){
                    case TipoDato.ENTERO ->{
                        this.tipo.setTipo(TipoDato.ENTERO);
                        return (int) op1 - (int) op2;
                    }
                    case TipoDato.DECIMAL ->{
                        this.tipo.setTipo(TipoDato.DECIMAL);
                        return (int) op1 - (double) op2;
                    }

                    default-> {
                        return new Errores("SEMANTICO", "resta erronea", this.linea, this.columna);
                    }
                }
            }
            case TipoDato.DECIMAL-> {
                switch (tipo2) {
                    case TipoDato.ENTERO->{
                        this.tipo.setTipo(TipoDato.DECIMAL);
                        return (double) op1 - (int) op2;
                
                    }
                    case TipoDato.DECIMAL->{
                        this.tipo.setTipo(TipoDato.DECIMAL);
                        return (double)op1 - (double)op2;

                    }
                    
                    default ->{
                        return new Errores("SEMANTICO", "resta erronea", this.linea, this.columna);
                    }
                }
            }

            default ->{
                return new Errores("SEMANTICO", "resta erronea", this.linea, this.columna);
            }
        }
        
        }
        public Object negacion(Object op1) {
        var opU = this.opUnico.tipo.getTipo();
        switch (opU) {
            case TipoDato.ENTERO -> {
                this.tipo.setTipo(TipoDato.ENTERO);
                return (int) op1 * -1;
            }
            
            default -> {
                return new Errores("SEMANTICO", "Negacion erronea", this.linea, this.columna);
            }
        }
    }
        
    @Override
    public String generarast(Arbol arbol, String anterior){
        String nodo=arbol.getContador();
        String res = nodo + " [label=\"" + this.operacion + "\"];\n"
                   + anterior + " -> " + nodo + ";\n";
        
        if (this.opUnico != null) {
            res += this.opUnico.generarast(arbol, nodo);
        } else {
            res += this.operador1.generarast(arbol, nodo);
            res += this.operador2.generarast(arbol, nodo);
        }
        return res;
    }
    


}