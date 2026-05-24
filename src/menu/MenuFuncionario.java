package menu;

import entidades.Funcionario;
import entidades.Pessoa;
import repositorio.LojaRepositorio;
import java.util.Scanner;

public class MenuFuncionario {

    private Scanner sc;
    private LojaRepositorio repo;
    private int proximoId;

    public MenuFuncionario(Scanner sc) {
        this.sc = sc;
        this.repo = LojaRepositorio.getInstancia();
        this.proximoId = 1;
    }

    public void exibirMenu() {
        int opcao;
        do {
            System.out.println("\n===== MENU FUNCIONÁRIO =====");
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
        System.out.print("Cargo: ");
        String cargo = sc.nextLine();
        System.out.print("Salário: ");
        double salario = sc.nextDouble();
        sc.nextLine();

        repo.getFuncionarios().add(new Funcionario(proximoId++, nome, cargo, salario));
        System.out.println("Funcionário cadastrado com sucesso!");
    }

    public void listar() {
        if (repo.getFuncionarios().isEmpty()) {
            System.out.println("Nenhum funcionário cadastrado.");
            return;
        }
        System.out.println("\n===== FUNCIONÁRIOS =====");
        // Polimorfismo: referência do tipo Pessoa chama exibirInfo() de Funcionario
        for (Pessoa p : repo.getFuncionarios()) {
            p.exibirInfo();
            System.out.println("------------------------");
        }
    }

    private void buscar() {
        System.out.print("ID do funcionário: ");
        int id = sc.nextInt();
        sc.nextLine();
        Funcionario f = encontrarPorId(id);
        if (f != null) f.exibirInfo();
        else System.out.println("Funcionário não encontrado.");
    }

    private void editar() {
        System.out.print("ID do funcionário: ");
        int id = sc.nextInt();
        sc.nextLine();
        Funcionario f = encontrarPorId(id);
        if (f == null) { System.out.println("Funcionário não encontrado."); return; }

        System.out.print("Novo nome (" + f.getNome() + "): ");
        String nome = sc.nextLine();
        if (!nome.isBlank()) f.setNome(nome);

        System.out.print("Novo cargo (" + f.getCargo() + "): ");
        String cargo = sc.nextLine();
        if (!cargo.isBlank()) f.setCargo(cargo);

        System.out.print("Novo salário (" + f.getSalario() + "): ");
        double salario = sc.nextDouble();
        sc.nextLine();
        if (salario > 0) f.setSalario(salario);

        System.out.println("Funcionário atualizado com sucesso!");
    }

    private void remover() {
        System.out.print("ID do funcionário: ");
        int id = sc.nextInt();
        sc.nextLine();
        boolean removido = repo.getFuncionarios().removeIf(f -> f.getId() == id);
        System.out.println(removido ? "Funcionário removido!" : "Funcionário não encontrado.");
    }

    public Funcionario encontrarPorId(int id) {
        for (Funcionario f : repo.getFuncionarios()) {
            if (f.getId() == id) return f;
        }
        return null;
    }
}
