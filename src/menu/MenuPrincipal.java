package menu;

import java.util.Scanner;

public class MenuPrincipal {

    private Scanner sc;
    private MenuProduto menuProduto;
    private MenuCliente menuCliente;
    private MenuFuncionario menuFuncionario;
    private MenuPedido menuPedido;

    public MenuPrincipal() {
        this.sc = new Scanner(System.in);
        this.menuProduto    = new MenuProduto(sc);
        this.menuCliente    = new MenuCliente(sc);
        this.menuFuncionario = new MenuFuncionario(sc);
        this.menuPedido     = new MenuPedido(sc, menuCliente, menuProduto);
    }

    public void iniciar() {
        int opcao;
        do {
            System.out.println("\n=============================");
            System.out.println("     SISTEMA VAREJO");
            System.out.println("=============================");
            System.out.println("1 - Produtos");
            System.out.println("2 - Clientes");
            System.out.println("3 - Funcionários");
            System.out.println("4 - Pedidos");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1: menuProduto.exibirMenu();     break;
                case 2: menuCliente.exibirMenu();     break;
                case 3: menuFuncionario.exibirMenu(); break;
                case 4: menuPedido.exibirMenu();      break;
                case 0: System.out.println("Sistema encerrado."); break;
                default: System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }
}
