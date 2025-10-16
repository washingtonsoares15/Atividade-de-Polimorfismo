public class Suporte extends Funcionario {
    public static final double AJUDACUSTO = 200.00;

    public Suporte(double salarioBase) {
        super(salarioBase);
    }

    @Override
    public double calcularSalarioFinal() {
        double salarioFinal = salarioBase + AJUDACUSTO;
        return salarioFinal;
    }
}