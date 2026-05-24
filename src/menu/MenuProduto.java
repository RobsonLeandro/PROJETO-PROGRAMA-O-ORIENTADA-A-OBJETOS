package menu;

import entidades.Produto;
import repositorio.LojaRepositorio;
import java.util.Scanner;

public class MenuProduto {

    private Scanner sc;
    private LojaRepositorio repo;
    private int proximoId;

    public MenuProduto(Scanner sc) {
        this.sc = sc;
        this.repo = LojaRepositorio.getInstancia();
        this.proximoId = 1;
    }

    public void exibirMenu() {
        int opcao;
        do {
            System.out.println("\n===== MENU PRODUTO =====");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar todos");
            System.out.println("3 - Buscar por ID");
            System.out.println("4 - Editar");
            System.out.println("5 - Remover");
            System.out.println("0 - Voltar");
            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1: cadastrar(); break;
                case 2: listar();    break;
                case 3: buscar();    break;
                case 4: editar();    break;
                case 5: remover();   break;
                case 0: break;
                default: System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void cadastrar() {
        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Preço: ");
        double preco = sc.nextDouble();

        System.out.print("Estoque: ");
        int estoque = sc.nextInt();
        sc.nextLine();

        repo.getProdutos().add(new Produto(proximoId++, nome, preco, estoque));
        System.out.println("Produto cadastrado com sucesso!");
    }

    public void listar() {
        if (repo.getProdutos().isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }
        System.out.println("\n===== PRODUTOS =====");
        for (Produto p : repo.getProdutos()) {
            p.exibirInfo();
            System.out.println("--------------------");
        }
    }

    private void buscar() {
        System.out.print("ID do produto: ");
        int id = sc.nextInt();
        sc.nextLine();
        Produto p = encontrarPorId(id);
        if (p != null) {
            p.exibirInfo();
        } else {
            System.out.println("Produto não encontrado.");
        }
    }

    private void editar() {
        System.out.print("ID do produto: ");
        int id = sc.nextInt();
        sc.nextLine();
        Produto p = encontrarPorId(id);
        if (p == null) { System.out.println("Produto não encontrado."); return; }

        System.out.print("Novo nome (" + p.getNome() + "): ");
        String nome = sc.nextLine();
        if (!nome.isBlank()) p.setNome(nome);

        System.out.print("Novo preço (" + p.getPreco() + "): ");
        double preco = sc.nextDouble();
        if (preco > 0) p.setPreco(preco);

        System.out.print("Novo estoque (" + p.getEstoque() + "): ");
        int estoque = sc.nextInt();
        sc.nextLine();
        if (estoque >= 0) p.setEstoque(estoque);

        System.out.println("Produto atualizado com sucesso!");
    }

    private void remover() {
        System.out.print("ID do produto: ");
        int id = sc.nextInt();
        sc.nextLine();
        boolean removido = repo.getProdutos().removeIf(p -> p.getId() == id);
        System.out.println(removido ? "Produto removido!" : "Produto não encontrado.");
    }

    public Produto encontrarPorId(int id) {
        for (Produto p : repo.getProdutos()) {
            if (p.getId() == id) return p;
        }
        return null;
    }
}
