/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package expresiones;

/**
 *
 * @author compu
 */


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
public class Relacionales extends Instruccion {
    private Instruccion operador1;
    private Instruccion operador2;
    private OperadoresRelacionales operacion;

    
    
    public Relacionales(Instruccion operador1, Instruccion operador2, OperadoresRelacionales operacion, int linea, int columna) {
        super(new Tipo(TipoDato.BOOLEANO), linea, columna);
        this.operador1 = operador1;
        this.operador2 = operador2;
        this.operacion = operacion;
        
    }

    @Override
    public Object interpretar(Arbol arbol, TablaSimbolo tabla) {
            Object opIzq = null, opDer = null;
            opIzq = this.operador1.interpretar(arbol, tabla);
            if (opIzq instanceof Errores) {
                return opIzq;
            }
            opDer = this.operador2.interpretar(arbol, tabla);
            if (opDer instanceof Errores) {
                return opDer;
            }
        

        return switch (operacion) {
            case IGUAL_IGUAL ->
                this.igual_igual(opIzq, opDer);

            case MAYOR ->
                this.mayor_que(opIzq, opDer);
            
            default ->
                new Errores("SEMANTICO", "Operador invalido", this.linea, this.columna);
        };
    }

    public Object igual_igual(Object op1, Object op2) {
        var tipo1 = this.operador1.tipo.getTipo();
        var tipo2 = this.operador2.tipo.getTipo();

        switch (tipo1) {
            case TipoDato.ENTERO -> {
                switch (tipo2) {
                    case TipoDato.ENTERO -> {
                        this.tipo.setTipo(TipoDato.BOOLEANO);
                        return (int) op1 == (int) op2;
                    }
                    case TipoDato.DECIMAL -> {
                        this.tipo.setTipo(TipoDato.BOOLEANO);
                        return (int) op1 == (double) op2;
                    }

                    
                    default -> {
                        return new Errores("SEMANTICO", "relacional erronea", this.linea, this.columna);
                    }
                }
            }
            case TipoDato.DECIMAL -> {
                switch (tipo2) {
                    case TipoDato.ENTERO -> {
                        this.tipo.setTipo(TipoDato.BOOLEANO);
                        return (double) op1 + (int) op2;
                    }

                    default -> {
                        return new Errores("SEMANTICO", "relacional erronea", this.linea, this.columna);
                    }
                }
            }



            default -> {
                return new Errores("SEMANTICO", "relacional erronea", this.linea, this.columna);

            }
        }
    }
        public Object mayor_que(Object op1, Object op2) {
        var tipo1 = this.operador1.tipo.getTipo();
        var tipo2 = this.operador2.tipo.getTipo();
        
        switch (tipo1){
            case TipoDato.ENTERO->{
                switch (tipo2){
                    case TipoDato.ENTERO ->{
                        this.tipo.setTipo(TipoDato.BOOLEANO);
                        return (int) op1 > (int) op2;
                    }
                    case TipoDato.DECIMAL ->{
                        this.tipo.setTipo(TipoDato.BOOLEANO);
                        return (int) op1 > (double) op2;
                    }

                    default-> {
                        return new Errores("SEMANTICO", "relacional erronea", this.linea, this.columna);
                    }
                }
            }
            

            default ->{
                return new Errores("SEMANTICO", "relacional erronea", this.linea, this.columna);
            }
        }
        
        }
        
        @Override
        public String generarast(Arbol arbol, String anterior) {
        String nodo = arbol.getContador();
        String res = nodo + " [label=\"" + this.operacion + "\"];\n"
                   + anterior + " -> " + nodo + ";\n";
        res += this.operador1.generarast(arbol, nodo);
        res += this.operador2.generarast(arbol, nodo);
        return res;
    }
    


}