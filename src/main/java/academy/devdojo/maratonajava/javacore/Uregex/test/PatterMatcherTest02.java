package academy.devdojo.maratonajava.javacore.Uregex.test;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PatterMatcherTest02 {
    public static void main(String[] args) {
        // \d = Todos os digitos
        // \D = Tudu que não for digito
        // \s = Espaços em branco \t \n \f \r
        // \S = Todos os caracteres excluindo os brancos(espaços)
        // \w = a-z A-Z, digitos, _
        // \W = Tudo que não for incluso no \w

        // String regex = "ab";
        String regex = "\\d";
        String texto = "abaaba";
        String textoNumerico = "hhj212gvh21";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(textoNumerico);
        System.out.println("Texto:  "+ textoNumerico);
        System.out.println("Indice: 0123456789");
        System.out.println("Regex: "+regex);
        System.out.println("Posições encontradas");

        while (matcher.find()){
            System.out.print(matcher.start()+" "+matcher.group()+"\n");
        }
    }
}
