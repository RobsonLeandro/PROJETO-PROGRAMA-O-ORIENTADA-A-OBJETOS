package entidades;

public class Cliente extends Pessoa {

    private String cpf;
    private String telefone;

    public Cliente(int id, String nome, String cpf, String telefone) {
        super(id, nome);
        this.cpf = cpf;
        this.telefone = telefone;
    }

    @Override
    public void exibirInfo() {
        System.out.println("--- Cliente ---");
        System.out.println("ID:       " + id);
        System.out.println("Nome:     " + nome);
        System.out.println("CPF:      " + cpf);
        System.out.println("Telefone: " + telefone);
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    @Override
    public String toString() {
        return "Cliente [" + id + "] " + nome;
    }
}
