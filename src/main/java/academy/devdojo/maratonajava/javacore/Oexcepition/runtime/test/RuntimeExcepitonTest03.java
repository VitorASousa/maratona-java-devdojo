package academy.devdojo.maratonajava.javacore.Oexcepition.runtime.test;

public class RuntimeExcepitonTest03 {
    public static void main(String[] args) {
        abreConexao();
    }

    private static String abreConexao() {
        try {
            System.out.println("Abrindo o arquivo");
            System.out.println("Escrevendo dados no Arquivo");
            return "conexão aberta";
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            System.out.println("Fechando orecurso liberado pelo SO");
        }
        return null;
    }

    private static void abreConexao2() {
        try {
            System.out.println("Abrindo o arquivo");
            System.out.println("Escrevendo dados no Arquivo");
        }finally {
            System.out.println("Fechando orecurso liberado pelo SO");
        }
    }
}
