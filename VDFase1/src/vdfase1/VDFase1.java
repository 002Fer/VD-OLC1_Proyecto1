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
        
        javax.swing.SwingUtilities.invokeLater(() -> {
            new Interfaz.Interfaz().setVisible(true);
        });
        /*
        try {
            String texto = """
                           int var1=8;
                           var1=15;
                           int VAR2=10;
                           if (var1 > VAR2) {
                            Console.Writeline("var1 es mayor");
                           }
                           if (VAR2 > var1) {
                               Console.Writeline("no entra");
                               
                           } else {
                                Console.Writeline("entro al else");
                           
                                int var5=25;
                                int var6=75;
                                int total= var5+var6;
                                if(var6>var5){
                           Console.Writeline("");
                                Console.Writeline("nota exelente, si entra anidado aca");
                                Console.Writeline(total);
                           
                                }
                           
                            }
                           if (VAR2 > var1) {
                            Console.Writeline("tampoco entra");
                           }
                            Console.Writeline("esto es un error");
                            Console.Writeline("");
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
        }   */    
    }
    
}
