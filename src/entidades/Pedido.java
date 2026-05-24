package entidades;

import java.util.ArrayList;

public class Pedido {

    private int id;
    private Cliente cliente;
    private ArrayList<ItemPedido> itens;
    private double valorTotal;

    public Pedido(int id, Cliente cliente) {
        this.id = id;
        this.cliente = cliente;
        this.itens = new ArrayList<>();
        this.valorTotal = 0;
    }

    // Retorna false se não houver estoque suficiente
    public boolean adicionarItem(Produto produto, int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Quantidade inválida.");
            return false;
        }
        if (produto.getEstoque() < quantidade) {
            System.out.println("Estoque insuficiente! Disponível: " + produto.getEstoque());
            return false;
        }
        ItemPedido item = new ItemPedido(produto, quantidade);
        itens.add(item);
        valorTotal += item.getSubtotal();
        produto.setEstoque(produto.getEstoque() - quantidade);
        return true;
    }

    public void exibirInfo() {
        System.out.println("--- Pedido #" + id + " ---");
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Itens:");
        for (ItemPedido item : itens) {
            System.out.println(item);
        }
        System.out.printf("Valor Total: R$ %.2f%n", valorTotal);
    }

    public int getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public ArrayList<ItemPedido> getItens() { return itens; }
    public double getValorTotal() { return valorTotal; }

    @Override
    public String toString() {
        return "Pedido [" + id + "] Cliente: " + cliente.getNome()
            + " | Total: R$ " + String.format("%.2f", valorTotal);
    }
}
