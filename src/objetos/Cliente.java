package objetos;

import java.util.ArrayList;

public class Cliente {

    String nome;
    String cpf;
    public ArrayList<Pedido> pedidos = new ArrayList<>();

    public Cliente() {
    }

    public Cliente(String cpf, String nome, ArrayList<Pedido> pedidos) {
        this.cpf = cpf;
        this.nome = nome;
        this.pedidos = pedidos;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public ArrayList<Pedido> getPedidos() {
        return pedidos;
    }

    public void setPedidos(ArrayList<Pedido> pedidos) {
        this.pedidos = pedidos;
    }

    @Override
    public String toString() {
        return "Cliente: " + nome + "  CPF: " + cpf;
    }
}

