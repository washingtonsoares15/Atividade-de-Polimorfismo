public class Main {
    public static void main(String[] args) throws Exception {
        
        Funcionario desen = new Desenvolvedor(4000.00);
        Funcionario supor = new Suporte(3000.00);
        
        System.out.printf("O salário final do desenvolvedor é: R$ %.2f%n", desen.calcularSalarioFinal());
        System.out.printf("O salário final do suporte  é: R$  %.2f%n", supor.calcularSalarioFinal());
    }
}
