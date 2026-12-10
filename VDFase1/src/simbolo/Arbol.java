/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package simbolo;

import java.util.LinkedList;
import abstracto.Instruccion;
import excepciones.Errores;

/**
 *
 * @author compu
 */
public class Arbol {
    private LinkedList<Instruccion> instrucciones;
    private String consola;
    private TablaSimbolo tablaGlobal;
    private LinkedList<Errores> errores;
    //tablaFunciones
    
    public Arbol(LinkedList<Instruccion> instrucciones) {
        this.instrucciones = instrucciones;
        this.tablaGlobal = new TablaSimbolo();
        this.errores = new LinkedList<>();
        this.consola="";
    }

    public LinkedList<Instruccion> getInstrucciones() {
        return instrucciones;
    }

    public void setInstrucciones(LinkedList<Instruccion> instrucciones) {
        this.instrucciones = instrucciones;
    }

    public String getConsola() {
        return consola;
    }

    public void setConsola(String consola) {
        this.consola = consola;
    }

    public TablaSimbolo getTablaGlobal() {
        return tablaGlobal;
    }

    public void setTablaGlobal(TablaSimbolo tablaGlobal) {
        this.tablaGlobal = tablaGlobal;
    }

    public LinkedList<Errores> getErrores() {
        return errores;
    }

    public void setErrores(LinkedList<Errores> errores) {
        this.errores = errores;
    }
    public void Print(String valor){
        this.consola += valor + "\n";
        //console.Writeln 
        
    }
    
    
}
