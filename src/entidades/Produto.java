package entidades;

public class Produto {

    private int id;
    private String nome;
    private double preco;
    private int estoque;

    public Produto(int id, String nome, double preco, int estoque) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    public void exibirInfo() {
        System.out.println("--- Produto ---");
        System.out.println("ID:      " + id);
        System.out.println("Nome:    " + nome);
        System.out.printf ("Preço:   R$ %.2f%n", preco);
        System.out.println("Estoque: " + estoque + " un.");
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public int getEstoque() { return estoque; }

    public void setNome(String nome) { this.nome = nome; }
    public void setPreco(double preco) { this.preco = preco; }
    public void setEstoque(int estoque) { this.estoque = estoque; }

    @Override
    public String toString() {
        return "Produto [" + id + "] " + nome + " - R$ " + String.format("%.2f", preco) + " (estoque: " + estoque + ")";
    }
}
