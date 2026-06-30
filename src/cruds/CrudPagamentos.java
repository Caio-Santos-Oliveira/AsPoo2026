package cruds;
import objetos.*;
import tiposDePagamentos.*;

public class CrudPagamentos {

    public static void menuPagamentos(Pedido pedido) {
        System.out.println("Valor total: R$" + calcularTotal(pedido));
        System.out.println("Forma de pagamento:");
        System.out.println("1 - Pix");
        System.out.println("2 - Cartão");
        System.out.println("3 - Dinheiro");
        int opcao = Integer.parseInt(IO.readln("Escolha: "));

        Pagamento pagamento = PagamentoFactory.criarPagamento(opcao);
        if (pagamento == null) {
            System.out.println("Opção inválida.");
            return;
        }
        double total = calcularTotal(pedido);

        String temCupom = IO.readln("Possui cupom de desconto? (s/n): ");
        if (temCupom.equalsIgnoreCase("s")) {
            double desconto = Double.parseDouble(IO.readln("Digite o valor do desconto: R$"));
            total = total - desconto;
            if (total <= 0) {
                System.out.println("Desconto cobre o valor total. Pagamento concluído!");
                pedido.setPago(true);
                return;
            }
            System.out.println("Valor com desconto: R$" + total);
        }

        pagamento.efetuarPagamento(pedido, total);
    }

    public static double calcularTotal(Pedido pedido) {
        double total = 0;
        for (int i = 0; i < pedido.getProdutos().size(); i++) {
            total += pedido.getProdutos().get(i).getValor();
        }
        return total;
    }
}

