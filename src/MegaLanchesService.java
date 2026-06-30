import objetos.*;
import cruds.*;

public class MegaLanchesService {

    public void MegaLancheServiceInicio(CrudProdutos crudProdutos,CrudClientes crudClientes,CrudPedidos crudPedidos) {
        System.out.println("Bem vindo ao MEGA Lanches");
        System.out.println("Temos tudo que você quiser comer!!");

        int opcao = 0;
        do {
            System.out.println("_______________");
            System.out.println("LISTA DE MENUS: ");
            System.out.println("1-Menu Clientes ");
            System.out.println("2-Menu Pedidos ");
            System.out.println("3-Menu Produtos ");
            System.out.println("4-Cozinha ");
            System.out.println("5-Pagamentos ");
            System.out.println("0-Sair ");
            opcao = Integer.parseInt(IO.readln("Qual o menu desejado? "));
            switch (opcao){
                case 1:
                    crudClientes.menuClientes();
                    break;
                case 2:
                    String cpfDigitado = IO.readln("Qual o CPF do cliente?");
                    Cliente clienteAtual = null;
                    for (int i = 0; i < crudClientes.clientes.size(); i++) {
                        if (crudClientes.clientes.get(i) != null && crudClientes.clientes.get(i).getCpf().equals(cpfDigitado)) {
                            clienteAtual = crudClientes.clientes.get(i);
                            break;
                        }
                    }
                    if (clienteAtual != null) {
                        crudPedidos.menuPedidos(clienteAtual, crudProdutos);
                    } else {
                        System.out.println("Esse CPF não existe no nosso cadastro.");
                    }
                    break;
                case 3:
                    crudProdutos.menuProdutos();
                    break;
                case 4:
                    if (crudPedidos.pedidos.isEmpty()) {
                        System.out.println("Não há pedidos cadastrados.");
                        break;
                    }
                    System.out.println("=== PEDIDOS CADASTRADOS ===");
                    for (int i = 0; i < crudPedidos.pedidos.size(); i++) {
                        System.out.println((i + 1) + " - " + crudPedidos.pedidos.get(i));
                    }
                    int pedidoEscolhido = Integer.parseInt(IO.readln("Escolha o número do pedido: "));
                    if (pedidoEscolhido < 1 || pedidoEscolhido > crudPedidos.pedidos.size()) {
                        System.out.println("Pedido inválido.");
                        break;
                    }
                    Pedido pedido = crudPedidos.pedidos.get(pedidoEscolhido - 1);
                    System.out.println("\nNovo status:");
                    System.out.println("1 - Pedido Registrado");
                    System.out.println("2 - Pedido em Preparo");
                    System.out.println("3 - Pedido Finalizado");

                    int opcaoStatus = Integer.parseInt(IO.readln("Escolha uma opção: "));

                    switch (opcaoStatus) {
                        case 1:
                            pedido.setStatus("pedidoRegistrado");
                            break;
                        case 2:
                            pedido.setStatus("pedidoEmPreparo");
                            break;
                        case 3:
                            pedido.setStatus("pedidoFinalizado");
                            break;
                        default:
                            System.out.println("Opção inválida.");
                            break;
                    }
                    System.out.println("Status alterado.");
                    System.out.println(">> Notificação para " + pedido.getCliente().getNome() + ": seu pedido mudou para " + pedido.getStatus());
                    break;
                case 5:
                    String cpfPagamento = IO.readln("Qual o CPF do cliente?");
                    Cliente clientePagamento = null;
                    for (int i = 0; i < crudClientes.clientes.size(); i++) {
                        if (crudClientes.clientes.get(i).getCpf().equals(cpfPagamento)) {
                            clientePagamento = crudClientes.clientes.get(i);
                            break;
                        }
                    }
                    if (clientePagamento == null) {
                        System.out.println("CPF não encontrado.");
                        break;
                    }
                    boolean temPendente = false;
                    for (int i = 0; i < clientePagamento.pedidos.size(); i++) {
                        if (!clientePagamento.pedidos.get(i).isPago()) {
                            System.out.println(i + " - " + clientePagamento.pedidos.get(i).toString());
                            temPendente = true;
                        }
                    }
                    if (!temPendente) {
                        System.out.println("Não há pedidos pendentes.");
                        break;
                    }
                    int pedidoParaPagar = Integer.parseInt(IO.readln("Escolha o pedido: "));
                    CrudPagamentos.menuPagamentos(clientePagamento.pedidos.get(pedidoParaPagar));
                    break;
                case 0:
                    break;
                default:
                    System.out.println("INVALIDO");
                    break;
            }
        } while (opcao != 0);
    }
}
