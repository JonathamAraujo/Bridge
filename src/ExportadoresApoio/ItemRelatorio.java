package ExportadoresApoio;

public class ItemRelatorio {

    String descricao;
    double valor;

    public ItemRelatorio(String descricao, double valor) {
        this.descricao = descricao;
        this.valor = valor;
    }

    public String getDescricao() {
        return this.descricao;
    }
    public double getValor() {
        return this.valor;
    }
}
