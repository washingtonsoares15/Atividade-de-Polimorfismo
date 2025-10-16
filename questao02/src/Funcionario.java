public class Funcionario {
    protected String nome;
    protected String cpf; 

    public Funcionario(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf; 
    }

    public double calcularSalario() {
        double salario = 1518.00; 
        return salario;
    }
}