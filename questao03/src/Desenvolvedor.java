public class Desenvolvedor extends Funcionario {
    public static final double BONUS = 0.10;

    public Desenvolvedor(double salarioBase) {
        super(salarioBase);
    }

    @Override
    public double calcularSalarioFinal() {
        double acrescimo = salarioBase * BONUS;
        double salarioFinal = salarioBase + acrescimo;
        return salarioFinal;
    }
    
}
