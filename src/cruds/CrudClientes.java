package cruds;
import objetos.*;
import java.util.ArrayList;

public class CrudClientes {

    public ArrayList<Cliente> clientes = new ArrayList<>();

    public void menuClientes() {
        int opcao = 0 ;

        do {
            System.out.println("_______________");
            System.out.println("CADASTRO DE CLIENTES: ");
            System.out.println("1-Adicionar ");
            System.out.println("2-Editar ");
            System.out.println("3-Listar ");
            System.out.println("4-Remover ");
            System.out.println("0-Sair ");
            opcao = Integer.parseInt(IO.readln("Digite a opção desejada: "));
            switch (opcao){
                case 1:
                    adicionarCliente();
                    break;
                case 2:
                    editarCliente();
                    break;
                case 3:
                    listarClientes();
                    break;
                case 4:
                    removerCliente();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("INVALIDO");
                    break;
            }
        } while (opcao != 0);
    }

    public void adicionarCliente(){
        String nome = IO.readln("Qual o nome do Cliente? ");
        String cpf = IO.readln("Qual o CPF do Cliente? ");
        ArrayList<Pedido> pedidos = new ArrayList<>();
        Cliente cliente = new Cliente(cpf,nome,pedidos);
        clientes.add(cliente);
    }

    public void editarCliente(){
        listarClientes();
        int clienteEscolhido = Integer.parseInt(IO.readln("Qual o id do cliente a editar?"));
        String nome = IO.readln("Qual o nome do Cliente? ");
        String cpf = IO.readln("Qual o CPF do Cliente? ");
        clientes.get(clienteEscolhido).setNome(nome);
        clientes.get(clienteEscolhido).setCpf(cpf);
    }

    public void listarClientes(){
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println("Id: " + i);
            System.out.println(clientes.get(i).toString());
        }
    }

    public void removerCliente(){
        listarClientes();
        int clienteEscolhido = Integer.parseInt(IO.readln("Qual o id do cliente a remover?"));
        clientes.remove(clienteEscolhido);
    }

}


