package academy.devdojo.maratonajava.javacore.Kenum.domaim;

public enum TipoCliente {
    PESSOA_FISICA(1, "Pessoa Física"),
    PESSOA_JURIDICA(2, "Pessoa Juridica");

    private final int VALOR;
    private final String nomeRelatorio;

    TipoCliente(int valor, String nomeRelatorio) {
        this.nomeRelatorio = nomeRelatorio;
        this.VALOR = valor;
    }

    public static TipoCliente tipoClientePorNomeRelatorio(String nomeRelatorio) {
        for (TipoCliente tipoCliente : values()) {
            if (tipoCliente.getNomeRelatorio().equals(nomeRelatorio)) {
                return tipoCliente;
            }
        }
        return null;
    }

    public String getNomeRelatorio() {
        return nomeRelatorio;
    }

    public int getVALOR() {
        return VALOR;
    }
}
