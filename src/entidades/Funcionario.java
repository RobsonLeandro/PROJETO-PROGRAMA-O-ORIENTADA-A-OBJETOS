package entidades;

public class Funcionario extends Pessoa {

    private String cargo;
    private double salario;

    public Funcionario(int id, String nome, String cargo, double salario) {
        super(id, nome);
        this.cargo = cargo;
        this.salario = salario;
    }

    @Override
    public void exibirInfo() {
        System.out.println("--- Funcionário ---");
        System.out.println("ID:      " + id);
        System.out.println("Nome:    " + nome);
        System.out.println("Cargo:   " + cargo);
        System.out.printf ("Salário: R$ %.2f%n", salario);
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    @Override
    public String toString() {
        return "Funcionário [" + id + "] " + nome + " - " + cargo;
    }
}
