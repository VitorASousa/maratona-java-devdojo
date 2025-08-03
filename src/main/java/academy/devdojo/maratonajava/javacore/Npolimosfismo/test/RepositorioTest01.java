package academy.devdojo.maratonajava.javacore.Npolimosfismo.test;

import academy.devdojo.maratonajava.javacore.Npolimosfismo.repositorio.Repositorio;
import academy.devdojo.maratonajava.javacore.Npolimosfismo.service.RepositorioArquivo;
import academy.devdojo.maratonajava.javacore.Npolimosfismo.service.RepositorioBancoDeDados;
import academy.devdojo.maratonajava.javacore.Npolimosfismo.service.RepositorioMemoria;

public class RepositorioTest01 {
    public static void main(String[] args) {
        Repositorio repositorio = new RepositorioMemoria();
        repositorio.salvar();

    }
}
