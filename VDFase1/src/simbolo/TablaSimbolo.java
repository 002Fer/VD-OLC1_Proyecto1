/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package simbolo;

import java.util.HashMap;

/**
 *
 * @author compu
 */
public class TablaSimbolo {
    private HashMap<String, Object> tablaActual;
    private TablaSimbolo tablaAnterior;
    private String nombreDato;
    
    public TablaSimbolo() {
        this.tablaActual = new HashMap<>();
        this.nombreDato = "";
    }
    public TablaSimbolo(TablaSimbolo tablaAnterior) {
        this.tablaActual = new HashMap<>();
        this.nombreDato = "";
        this.tablaAnterior = tablaAnterior;
    }
    
    
    
        public HashMap<String, Object> getTablaActual() {
        return tablaActual;
    }

    public TablaSimbolo getTablaAnterior() {
        return tablaAnterior;
    }

    public void setTablaAnterior(TablaSimbolo tablaAnterior) {
        this.tablaAnterior = tablaAnterior;
    }

    public void setTablaActual(HashMap<String, Object> tablaActual) {
        this.tablaActual = tablaActual;
    }

    public String getNombreDato() {
        return nombreDato;
    }

    public void setNombreDato(String nombreDato) {
        this.nombreDato = nombreDato;
    }
    
    public boolean setVariable(Simbolo simbolo){
        Simbolo busqueda =(Simbolo)this.tablaActual.get(simbolo.getId());
        if(busqueda== null){
            this.tablaActual.put(simbolo.getId(),simbolo);
            return true;
        }
        return false;
        
        
    }
    
    public Simbolo getVariable(String id){
     for(TablaSimbolo i= this; i!=null;i=i.getTablaAnterior()){
            Simbolo busqueda = (Simbolo) i.getTablaActual().get(id);
        if (busqueda != null) {
            return busqueda;
        }
        }
        
        return null;   
    }
    
}

//int val1=10;
//COnsole.Writeline(val1);