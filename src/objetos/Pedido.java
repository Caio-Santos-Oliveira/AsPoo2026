package objetos;

import java.util.ArrayList;

public class Pedido {

    double numero;
    Cliente cliente;
    ArrayList<Produto> produtos = new ArrayList<>();
    String status;
    boolean pago = false;

    public Pedido() {
    }

    public Pedido(double numero, Cliente cliente, ArrayList<Produto> produtos, String status, boolean pago) {
        this.numero = numero;
        this.cliente = cliente;
        this.produtos = produtos;
        this.status = status;
        this.pago = pago;
    }

    public double getNumero() {
        return numero;
    }

    public void setNumero(double numero) {
        this.numero = numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public ArrayList<Produto> getProdutos() {
        return produtos;
    }

    public void setProdutos(ArrayList<Produto> produtos) {
        this.produtos = produtos;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isPago() {
        return pago;
    }

    public void setPago(boolean pago) {
        this.pago = pago;
    }

    @Override
    public String toString() {
        return "n°" + (int)numero + " - Cliente: " + cliente.getNome() + " - Status: " + status;
    }
}

