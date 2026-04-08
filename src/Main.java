import Abstraçoes.Relatorio;
import Abstraçoes.RelatorioFinanceiro;
import Abstraçoes.RelatoriosVendas;
import ExportadoresApoio.ExportadorExcel;
import ExportadoresApoio.ExportadorPDF;
import ExportadoresApoio.ItemRelatorio;


public class Main {
    public static void main(String[] args) {
        ItemRelatorio produto1= new ItemRelatorio("Produto A",50.00);
        ItemRelatorio produto2= new ItemRelatorio("Produto B",200.00);
        ItemRelatorio produto3= new ItemRelatorio("Produto C",150.00);

        Relatorio relatorio = new RelatorioFinanceiro(new ExportadorPDF());
        relatorio.adicionarItem(produto1);
        relatorio.adicionarItem(produto2);
        relatorio.adicionarItem(produto3);
        relatorio.gerar(false);

        System.out.println();

        Relatorio relatorio1= new RelatorioFinanceiro(new ExportadorExcel());
        relatorio1.adicionarItem(produto1);
        relatorio1.adicionarItem(produto2);
        relatorio1.adicionarItem(produto3);
        relatorio1.gerar(true);

        System.out.println();

        Relatorio relatorio2= new RelatoriosVendas(new ExportadorPDF());
        relatorio2.adicionarItem(produto1);
        relatorio2.adicionarItem(produto2);
        relatorio2.adicionarItem(produto3);
        relatorio2.gerar(true);

        System.out.println();

        Relatorio relatorio3= new RelatoriosVendas(new ExportadorExcel());
        relatorio3.adicionarItem(produto1);
        relatorio3.adicionarItem(produto2);
        relatorio3.adicionarItem(produto3);
        relatorio3.gerar(false);
    }

}