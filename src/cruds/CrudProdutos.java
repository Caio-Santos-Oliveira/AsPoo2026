package cruds;
import objetos.*;
import java.util.ArrayList;

public class CrudProdutos {

    ArrayList<Produto> cardapio = new ArrayList<>();

    public void menuProdutos() {

        int opcao = 0;

        do {
            System.out.println("_______________");
            System.out.println("CADASTRO DE PRODUTOS: ");
            System.out.println("1-Adicionar ");
            System.out.println("2-Editar ");
            System.out.println("3-Listar ");
            System.out.println("4-Remover ");
            System.out.println("0-Sair ");
            opcao = Integer.parseInt(IO.readln("Digite a opção desejada: "));
            switch (opcao){
                case 1:
                    adicionarProduto();
                    break;
                case 2:
                    editarProduto();
                    break;
                case 3:
                    listarProdutos();
                    break;
                case 4:
                    removerProduto();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("INVALIDO");
                    break;
            }
        } while (opcao != 0);
    }

    public void adicionarProduto() {
        String nome = IO.readln("Qual o NOME desse produto? ");
        double valor = Double.parseDouble(IO.readln("Qual o VALOR de venda? "));
        Produto produto = new Produto(nome, valor);
        cardapio.add(produto);
    }

    public void editarProduto() {
        listarProdutos();
        int produtoEscolhido = Integer.parseInt(IO.readln("Qual o numero do produto a editar? "));
        String nome = IO.readln("Qual o NOME desse produto? ");
        double valor = Double.parseDouble(IO.readln("Qual o VALOR de venda? "));
        cardapio.get(produtoEscolhido).setNome(nome);
        cardapio.get(produtoEscolhido).setValor(valor);
    }

    public void listarProdutos() {
        for (int i = 0; i < cardapio.size(); i++) {
            System.out.println("Id: " + i);
            System.out.println(cardapio.get(i).toString());
        }
    }

    public void removerProduto() {
        listarProdutos();
        int produtoEscolhido = Integer.parseInt(IO.readln("Qual o numero do produto a remover? "));
        cardapio.remove(produtoEscolhido);
    }

}

