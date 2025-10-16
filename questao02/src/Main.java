public class Main {
    public static void main(String[] args) throws Exception {
        
        Funcionario[] listaDePagamento = new Funcionario[3];

        listaDePagamento[0] = new Funcionario("José", "123.897.568-21");
        listaDePagamento[1] = new Gerente("Francisca",  "258.456.987-91");
        listaDePagamento[2] = new Programador("Marcelo", "631.523.785-14");

        for (Funcionario func : listaDePagamento) {
            System.out.println("Funcionário: " + func.nome);
            System.out.println("CPF: " + func.cpf);
            System.out.println("Salário: R$ " + func.calcularSalario());
        }
    }
}