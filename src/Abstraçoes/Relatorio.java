package Abstraçoes;

import ExportadoresApoio.Exportador;
import ExportadoresApoio.ItemRelatorio;

import java.util.ArrayList;
import java.util.List;

public abstract class Relatorio {

    protected Exportador exportador;
    protected List<ItemRelatorio> itens;

    public Relatorio(Exportador exportador) {
        this.exportador = exportador;
        this.itens = new ArrayList<>();

    }

    public void adicionarItem(ItemRelatorio item){
        this.itens.add(item);
    }

    protected double calcularTotal(List<ItemRelatorio> itensfiltrados){
        double total = 0;
        for (ItemRelatorio item : itens) {
            total += item.getValor();
        }
        return total;
    }




    protected List<ItemRelatorio> filtrarItensDetalhados(boolean detalhado){
        if(detalhado){
            return this.itens;
        }
        List<ItemRelatorio> itensDetalhados = new ArrayList<>();
        for (ItemRelatorio item : itens) {
            if (item.getValor()>=100){
                itensDetalhados.add(item);
            }

        }
        return itensDetalhados;
    }
    public abstract void gerar(boolean detalhado);
}
