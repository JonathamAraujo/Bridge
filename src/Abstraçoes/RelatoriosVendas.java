package Abstraçoes;

import ExportadoresApoio.Exportador;
import ExportadoresApoio.ItemRelatorio;

import java.util.List;

public class RelatoriosVendas extends Relatorio {


    public RelatoriosVendas(Exportador exportador) {
        super(exportador);
    }

    @Override
    public void gerar(boolean detalhado) {
        List<ItemRelatorio> itensfiltrados= filtrarItensDetalhados(detalhado);
        double total=calcularTotal(itensfiltrados);
        exportador.exportar("Relatório de Vendas", itensfiltrados, total);

    }
}
