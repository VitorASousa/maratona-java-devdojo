package academy.devdojo.maratonajava.javacore.Npolimosfismo.service;

import academy.devdojo.maratonajava.javacore.Npolimosfismo.repositorio.Repositorio;

public class RepositorioBancoDeDados implements Repositorio {
    @Override
    public void salvar() {
        System.out.println("Salvando no Banco de Dados!");
    }
}
