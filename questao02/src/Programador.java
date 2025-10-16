public class Programador extends Funcionario {
    public Programador(String nome, String cpf) {
        super(nome, cpf);
    }

    @Override 
    public double calcularSalario() {
        double salario = 1518.00;
        double adicional = salario * 0.20;
        double salarioTotal = salario + adicional;
        return salarioTotal;
    }
}