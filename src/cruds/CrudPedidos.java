package cruds;
import objetos.*;

import java.util.ArrayList;

public class CrudPedidos {

    public ArrayList<Pedido> pedidos = new ArrayList<>();

    public void menuPedidos(Cliente cliente, CrudProdutos crudProdutos){
        int opcao = 0;

        do {
            System.out.println("_______________");
            System.out.println("MENU DE PEDIDOS: ");
            System.out.println("1-Adicionar ");
            System.out.println("2-Editar ");
            System.out.println("3-Listar ");
            System.out.println("4-Remover ");
            System.out.println("0-Sair ");
            opcao = Integer.parseInt(IO.readln("Digite a opção desejada: "));
            switch (opcao){
                case 1:
                    adicionarPedido(cliente, crudProdutos);
                    break;
                case 2:
                    editarPedido(cliente,crudProdutos);
                    break;
                case 3:
                    listarPedidos(cliente);
                    break;
                case 4:
                    removerPedido(cliente);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("INVALIDO");
                    break;
            }
        } while (opcao != 0);
    }
    public void adicionarPedido(Cliente cliente, CrudProdutos crudProdutos){
        double numero = Double.parseDouble(IO.readln("Qual o numero do pedido? "));
        ArrayList<Produto> produtos = new ArrayList<>();
        String continuar = "s";
        do {
            crudProdutos.listarProdutos();
            int produtoEscolhido = Integer.parseInt(IO.readln("Digite o numero do produto: "));
            produtos.add(crudProdutos.cardapio.get(produtoEscolhido));
            continuar = IO.readln("Deseja adicionar mais um produto? (s/n): ");
        } while (continuar.equalsIgnoreCase("s"));
        String status = "pedidoRegistrado";
        Pedido pedido = new Pedido(numero,cliente,produtos,status,false);
        cliente.pedidos.add(pedido);
        pedidos.add(pedido);
        String pagarAgora = IO.readln("Deseja efetuar o pagamento agora? (s/n): ");
        if (pagarAgora.equalsIgnoreCase("s")) {
            CrudPagamentos.menuPagamentos(pedido);
        }
    }

    public void editarPedido(Cliente cliente, CrudProdutos crudProdutos) {
        listarPedidos(cliente);
        int pedidoEscolhido = Integer.parseInt(IO.readln("Qual o id do pedido a editar? "));
        double numero = Double.parseDouble(IO.readln("Qual o numero do pedido? "));
        ArrayList<Produto> produtos = new ArrayList<>();
        String continuar = "s";
        do {
            crudProdutos.listarProdutos();
            int produtoEscolhido = Integer.parseInt(IO.readln("Digite o numero do produto: "));
            produtos.add(crudProdutos.cardapio.get(produtoEscolhido));
            continuar = IO.readln("Deseja adicionar mais um produto? (s/n): ");
        } while (continuar.equalsIgnoreCase("s"));
        cliente.pedidos.get(pedidoEscolhido).setNumero(numero);
        cliente.pedidos.get(pedidoEscolhido).setProdutos(produtos);
    }

    public void listarPedidos(Cliente cliente) {
        for (int i = 0; i < cliente.pedidos.size(); i++) {
            System.out.println("Id: " + i);
            System.out.println(cliente.pedidos.get(i).toString());
        }
    }

    public void removerPedido(Cliente cliente) {
        listarPedidos(cliente);
        int pedidoEscolhido = Integer.parseInt(IO.readln("Qual o id do pedido a remover? "));
        cliente.pedidos.remove(pedidoEscolhido);
    }
}

