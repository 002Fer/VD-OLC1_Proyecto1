/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vdfase1;

import Analizadores.parser;
import Analizadores.scanner;
import abstracto.Instruccion;
import excepciones.Errores;
import java.io.BufferedReader;
import java.io.StringReader;
import java.util.LinkedList;
import simbolo.Arbol;
import simbolo.TablaSimbolo;
/**
 *
 * @author compu
 */
public class VDFase1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        try {
            String texto = """
                           int var1=8 ;
                           Console.Writeline(var1);
                           var1=15;
                           Console.Writeline(var1);
                            
                           
                          
                           """;
            parser p = new parser(new scanner(new BufferedReader(new StringReader(texto))));
            var resultado = p.parse();
            var ast = new Arbol((LinkedList<Instruccion>) resultado.value);
            var tabla = new TablaSimbolo();
            for (var instruccion : ast.getInstrucciones()) {
                var res = instruccion.interpretar(ast, tabla);
                if(res instanceof Errores){
                    System.out.println(res);
                }
            }
            System.out.print(ast.getConsola());
        }catch(Exception ex){
            System.out.println("Algo salio mal");
            ex.printStackTrace();
        }       
    }
    
}
