package ExportadoresApoio;

import java.util.List;

public class ExportadorPDF implements Exportador {

    @Override
    public void exportar(String titulo, List<ItemRelatorio> itens, double total) {
        System.out.println("<====Exportando PDF====>");
        System.out.println("Titulo: " + titulo);
        System.out.println("Itens:");
        for (ItemRelatorio item : itens) {
            System.out.printf("- %s | R$%.2f\n", item.getDescricao(), item.getValor());
        }
        System.out.printf("Total: R$%.2f%n", total);
        System.out.println("<======================>");

    }
}
