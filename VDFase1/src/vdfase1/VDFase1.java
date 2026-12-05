/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vdfase1;

import Analizadores.parser;
import Analizadores.scanner;
import java.io.BufferedReader;
import java.io.StringReader;

/**
 *
 * @author compu
 */
public class VDFase1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        try {
            String texto = "Console.writeline(5+5+25+5/2+45*2);";
            parser p = new parser(new scanner(new BufferedReader(new StringReader(texto))));
            var resultado = p.parse();
            System.out.println(resultado.value);
        }catch(Exception ex){
            System.out.println("Algo salio mal");
        }
    }
    
}
