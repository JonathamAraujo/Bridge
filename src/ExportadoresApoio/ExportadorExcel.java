package ExportadoresApoio;

import java.util.List;

public class ExportadorExcel implements Exportador{
    @Override
    public void exportar(String titulo, List<ItemRelatorio> itens, double total) {

        System.out.println("<====Exportando Excel====>");
        System.out.printf("[" + titulo + "]");
        System.out.println("Descrição,valor");
        for (ItemRelatorio item : itens) {
            System.out.printf("%s,%.2f\n",item.getDescricao(),item.getValor());
        }
        System.out.printf("Total %.2f%n", total);
        System.out.println("<========================>");


    }
}
