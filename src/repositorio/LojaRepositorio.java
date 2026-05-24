package repositorio;

import entidades.*;
import java.util.ArrayList;

public class LojaRepositorio {

    private static LojaRepositorio instancia;

    private ArrayList<Produto> produtos;
    private ArrayList<Cliente> clientes;
    private ArrayList<Funcionario> funcionarios;
    private ArrayList<Pedido> pedidos;

    private LojaRepositorio() {
        produtos = new ArrayList<>();
        clientes = new ArrayList<>();
        funcionarios = new ArrayList<>();
        pedidos = new ArrayList<>();
    }

    public static LojaRepositorio getInstancia() {
        if (instancia == null) {
            instancia = new LojaRepositorio();
        }
        return instancia;
    }

    public ArrayList<Produto> getProdutos() { return produtos; }
    public ArrayList<Cliente> getClientes() { return clientes; }
    public ArrayList<Funcionario> getFuncionarios() { return funcionarios; }
    public ArrayList<Pedido> getPedidos() { return pedidos; }
}
