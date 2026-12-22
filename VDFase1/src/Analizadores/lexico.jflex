package Analizadores;

//importaciones
import java_cup.runtime.Symbol;
%%

//definicion de listas o cualquier otro necesario para los tokens o errores

//definiciones iniciales de flex

%init{
    yyline = 1;
    yycolumn = 1;

%init}

//declaraciones de caracteristicas de jflex
%cup
%class scanner
%public
%line
%char
%column
%full
//%debug

// definir los simbolos del sistema
PAR1 = "("
PAR2 = ")"
LLAVE1="{"
LLAVE2="}"
FINCADENA = ";"
COMA = ","
DOSPUNTOS = ":"
IGUALDAD= "=="
MAYOR_QUE= ">"
IGUAL="="

INT="int"
STRING="string"
VOID="void"
MAS = "+"
MENOS = "-"


BLANCOS = [\ \r\t\n\f]+
ENTERO = [0-9]+
DECIMAL = [0-9]+"."[0-9]+
ID=[a-zA-z][a-zA-Z0-9_]*
CADENA = [\"]([^\"])*[\"]
CHAR = \'(\\.|[^\\'])\'


// palabras reservadas
IMPRIMIR="Console.Writeline"
IF="if"
ELSE="else"
WHILE="while"
BREAK="break"
SWITCH="switch"
CASE="case"
DEFAULT="default"

// Definiciones de comentarios
COMENTARIO_SIMPLE = "//"[^\n]*
COMENTARIO_MULTILINEA = "/*"([^*]|\*+[^*/])*"*"+"/"
%%




<YYINITIAL> {COMENTARIO_SIMPLE} {} // Ignorar comentarios de una línea
<YYINITIAL> {COMENTARIO_MULTILINEA} {} // Ignorar comentarios multilínea

<YYINITIAL> {IMPRIMIR} {return new Symbol(sym.IMPRIMIR, yyline, yycolumn,yytext());}
<YYINITIAL> {INT} {return new Symbol(sym.INT, yyline, yycolumn,yytext());}
<YYINITIAL> {STRING} {return new Symbol(sym.STRING, yyline, yycolumn,yytext());}
<YYINITIAL> {VOID} {return new Symbol(sym.VOID, yyline, yycolumn,yytext());}
<YYINITIAL> {IF} {return new Symbol(sym.IF, yyline, yycolumn,yytext());}
<YYINITIAL> {ELSE} {return new Symbol(sym.ELSE, yyline, yycolumn,yytext());}
<YYINITIAL> {WHILE} {return new Symbol(sym.WHILE, yyline, yycolumn,yytext());}
<YYINITIAL> {BREAK} {return new Symbol(sym.BREAK, yyline, yycolumn,yytext());}
<YYINITIAL> {SWITCH} {return new Symbol(sym.SWITCH, yyline, yycolumn,yytext());}
<YYINITIAL> {CASE} {return new Symbol(sym.CASE, yyline, yycolumn,yytext());}
<YYINITIAL> {DEFAULT} {return new Symbol(sym.DEFAULT, yyline, yycolumn,yytext());}

//Expresiones regulares
<YYINITIAL> {ID} {return new Symbol(sym.ID, yyline, yycolumn,yytext());}
<YYINITIAL> {DECIMAL}   {return new Symbol(sym.DECIMAL, yyline, yycolumn,yytext());}
<YYINITIAL> {ENTERO}    {return new Symbol(sym.ENTERO, yyline, yycolumn,yytext());}
<YYINITIAL> {CADENA} {
    String cadena = yytext();
    cadena = cadena.substring(1, cadena.length()-1);
    return new Symbol(sym.CADENA, yyline, yycolumn,cadena);
    }
<YYINITIAL> {CHAR} {return new Symbol(sym.CHAR, yyline, yycolumn,yytext());}


//Simbolos a usar en el analizador

<YYINITIAL> {MAS}       {return new Symbol(sym.MAS, yyline, yycolumn,yytext());}
<YYINITIAL> {MENOS}     { return new Symbol(sym.MENOS, yyline, yycolumn,yytext());}

<YYINITIAL> {PAR1}      {
                        return new Symbol(sym.PAR1, yyline, yycolumn,yytext());
                        }
<YYINITIAL> {PAR2}      {
                        return new Symbol(sym.PAR2, yyline, yycolumn,yytext());
                        }
<YYINITIAL> {LLAVE1}      {return new Symbol(sym.LLAVE1, yyline, yycolumn,yytext());}
<YYINITIAL> {LLAVE2}      {return new Symbol(sym.LLAVE2, yyline, yycolumn,yytext());}
<YYINITIAL> {FINCADENA}   {return new Symbol(sym.FINCADENA, yyline, yycolumn,yytext());}
<YYINITIAL> {COMA}        {return new Symbol(sym.COMA, yyline, yycolumn,yytext());}
<YYINITIAL> {DOSPUNTOS}   {return new Symbol(sym.DOSPUNTOS, yyline, yycolumn,yytext());}

<YYINITIAL> {IGUALDAD}      {return new Symbol(sym.IGUALDAD, yyline, yycolumn,yytext());}
<YYINITIAL> {MAYOR_QUE}   {return new Symbol(sym.MAYOR_QUE, yyline, yycolumn,yytext());}

<YYINITIAL> {IGUAL}   {return new Symbol(sym.IGUAL, yyline, yycolumn,yytext());}

<YYINITIAL> {BLANCOS}   {}
<YYINITIAL> . {
               System.out.println("El caracter "+
                yytext()+" NO pertenece al lenguaje"+ yyline+ yycolumn);
}
