public class Gerente extends Funcionario {
    public Gerente(String nome, String cpf) {
        super(nome, cpf);
    }

    @Override
    public double calcularSalario() {
        double salario = 1518.00;
        double bonificacao = 500.00; 
        double salarioTotal = salario + bonificacao;
        return salarioTotal; 
    }
}
