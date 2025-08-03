package academy.devdojo.maratonajava.javacore.Bintroducaometodos.domaim;

public class Calculadora {

    public void somaDoisNumeros(){
        System.out.println(10 + 10);
    }

    public void subtraiDoisNumeros(){
        System.out.println(12 - 4);
    }

    public void multiplicaDoisNumeros(int a, int b){
        System.out.println(a * b);
    }

    public double divideDoisnumeros(double a, double b){

        if (b == 0) {
            return 0;
        }
        return a / b;
    }

    public void imprimindoDivisaoDeDoisNumeros(double a, double b){
        if (b != 0){
            System.out.println( a / b);
            return;
        }
        System.out.println("Não existe divião por 0");
    }

    public void alteraDoisNumeros(int a, int b){
        a = 99;
        b = 33;
        System.out.println("Dentro do alteraDoisNumeros");
        System.out.println("a: "+a);
        System.out.println("b: "+b);
    }

    public  void somaArray(int[] numeros){
        int soma = 0;
        for (int num: numeros){
            soma += num;
        }
        System.out.println(soma);
    }

    public void somaVarArgs(int... numeros){
        int soma = 0;
        for (int num: numeros){
            soma += num;
        }
        System.out.println(soma);
    }
}
