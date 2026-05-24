package menu;

import entidades.Cliente;
import entidades.Pedido;
import entidades.Produto;
import repositorio.LojaRepositorio;
import java.util.Scanner;

public class MenuPedido {

    private Scanner sc;
    private LojaRepositorio repo;
    private MenuCliente menuCliente;
    private MenuProduto menuProduto;
    private int proximoId;

    public MenuPedido(Scanner sc, MenuCliente menuCliente, MenuProduto menuProduto) {
        this.sc = sc;
        this.repo = LojaRepositorio.getInstancia();
        this.menuCliente = menuCliente;
        this.menuProduto = menuProduto;
        this.proximoId = 1;
    }

    public void exibirMenu() {
        int opcao;
        do {
            System.out.println("\n===== MENU PEDIDO =====");
            System.out.println("1 - Criar pedido");
            System.out.println("2 - Listar todos");
            System.out.println("3 - Buscar por ID");
            System.out.println("4 - Remover pedido");
            System.out.println("5 - Consultar faturamento");
            System.out.println("0 - Voltar");
            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1: criar();               break;
                case 2: listar();              break;
                case 3: buscar();              break;
                case 4: remover();             break;
                case 5: consultarFaturamento(); break;
                case 0: break;
                default: System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void criar() {
        if (repo.getClientes().isEmpty() || repo.getProdutos().isEmpty()) {
            System.out.println("Cadastre clientes e produtos antes de criar um pedido.");
            return;
        }

        menuCliente.listar();
        System.out.print("ID do cliente: ");
        int idCliente = sc.nextInt();
        sc.nextLine();

        Cliente cliente = menuCliente.encontrarPorId(idCliente);
        if (cliente == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }

        Pedido pedido = new Pedido(proximoId, cliente);
        String continuar = "s";

        while (continuar.equalsIgnoreCase("s")) {
            menuProduto.listar();
            System.out.print("ID do produto: ");
            int idProduto = sc.nextInt();
            sc.nextLine();

            Produto produto = menuProduto.encontrarPorId(idProduto);
            if (produto == null) {
                System.out.println("Produto não encontrado.");
            } else {
                System.out.print("Quantidade: ");
                int qtd = sc.nextInt();
                sc.nextLine();

                boolean adicionado = pedido.adicionarItem(produto, qtd);
                if (adicionado) System.out.println("Item adicionado!");
            }

            System.out.print("Adicionar mais itens? (s/n): ");
            continuar = sc.nextLine();
        }

        if (pedido.getItens().isEmpty()) {
            System.out.println("Nenhum item adicionado. Pedido cancelado.");
            return;
        }

        repo.getPedidos().add(pedido);
        proximoId++;
        System.out.println("\nPedido criado com sucesso!");
        pedido.exibirInfo();
    }

    public void listar() {
        if (repo.getPedidos().isEmpty()) {
            System.out.println("Nenhum pedido cadastrado.");
            return;
        }
        System.out.println("\n===== PEDIDOS =====");
        for (Pedido p : repo.getPedidos()) {
            p.exibirInfo();
            System.out.println("--------------------");
        }
    }

    private void buscar() {
        System.out.print("ID do pedido: ");
        int id = sc.nextInt();
        sc.nextLine();
        Pedido p = encontrarPorId(id);
        if (p != null) p.exibirInfo();
        else System.out.println("Pedido não encontrado.");
    }

    private void remover() {
        System.out.print("ID do pedido: ");
        int id = sc.nextInt();
        sc.nextLine();

        Pedido pedido = encontrarPorId(id);
        if (pedido == null) {
            System.out.println("Pedido não encontrado.");
            return;
        }

        // Devolve os itens ao estoque ao remover o pedido
        for (var item : pedido.getItens()) {
            Produto p = item.getProduto();
            p.setEstoque(p.getEstoque() + item.getQuantidade());
        }

        repo.getPedidos().removeIf(p -> p.getId() == id);
        System.out.println("Pedido removido e estoque restaurado!");
    }

    private void consultarFaturamento() {
        if (repo.getPedidos().isEmpty()) {
            System.out.println("Nenhum pedido registrado. Faturamento: R$ 0,00");
            return;
        }
        double total = 0;
        for (Pedido p : repo.getPedidos()) {
            total += p.getValorTotal();
        }
        System.out.println("\n===== FATURAMENTO =====");
        System.out.println("Total de pedidos: " + repo.getPedidos().size());
        System.out.printf("Faturamento total: R$ %.2f%n", total);
    }

    private Pedido encontrarPorId(int id) {
        for (Pedido p : repo.getPedidos()) {
            if (p.getId() == id) return p;
        }
        return null;
    }
}
