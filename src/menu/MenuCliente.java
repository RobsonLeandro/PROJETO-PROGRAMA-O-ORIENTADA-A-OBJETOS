package menu;

import entidades.Cliente;
import entidades.Pessoa;
import repositorio.LojaRepositorio;
import java.util.Scanner;

public class MenuCliente {

    private Scanner sc;
    private LojaRepositorio repo;
    private int proximoId;

    public MenuCliente(Scanner sc) {
        this.sc = sc;
        this.repo = LojaRepositorio.getInstancia();
        this.proximoId = 1;
    }

    public void exibirMenu() {
        int opcao;
        do {
            System.out.println("\n===== MENU CLIENTE =====");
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
        System.out.print("CPF: ");
        String cpf = sc.nextLine();
        System.out.print("Telefone: ");
        String telefone = sc.nextLine();

        repo.getClientes().add(new Cliente(proximoId++, nome, cpf, telefone));
        System.out.println("Cliente cadastrado com sucesso!");
    }

    public void listar() {
        if (repo.getClientes().isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        System.out.println("\n===== CLIENTES =====");
        // Polimorfismo: referência do tipo Pessoa chama exibirInfo() de Cliente
        for (Pessoa p : repo.getClientes()) {
            p.exibirInfo();
            System.out.println("--------------------");
        }
    }

    private void buscar() {
        System.out.print("ID do cliente: ");
        int id = sc.nextInt();
        sc.nextLine();
        Cliente c = encontrarPorId(id);
        if (c != null) c.exibirInfo();
        else System.out.println("Cliente não encontrado.");
    }

    private void editar() {
        System.out.print("ID do cliente: ");
        int id = sc.nextInt();
        sc.nextLine();
        Cliente c = encontrarPorId(id);
        if (c == null) { System.out.println("Cliente não encontrado."); return; }

        System.out.print("Novo nome (" + c.getNome() + "): ");
        String nome = sc.nextLine();
        if (!nome.isBlank()) c.setNome(nome);

        System.out.print("Novo CPF (" + c.getCpf() + "): ");
        String cpf = sc.nextLine();
        if (!cpf.isBlank()) c.setCpf(cpf);

        System.out.print("Novo telefone (" + c.getTelefone() + "): ");
        String tel = sc.nextLine();
        if (!tel.isBlank()) c.setTelefone(tel);

        System.out.println("Cliente atualizado com sucesso!");
    }

    private void remover() {
        System.out.print("ID do cliente: ");
        int id = sc.nextInt();
        sc.nextLine();
        boolean removido = repo.getClientes().removeIf(c -> c.getId() == id);
        System.out.println(removido ? "Cliente removido!" : "Cliente não encontrado.");
    }

    public Cliente encontrarPorId(int id) {
        for (Cliente c : repo.getClientes()) {
            if (c.getId() == id) return c;
        }
        return null;
    }
}
