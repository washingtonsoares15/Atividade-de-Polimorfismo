public class Main {
    public static void main(String[] args) throws Exception {
        Calculadora calculadora = new Calculadora();

        int s1 = calculadora.somar(20, 40);
        int s2 = calculadora.somar(10, 20, 30);
        double s3 = calculadora.somar(7.5, 9.3); 


        System.out.println("Some os 2 números inteiros: " + s1);
        System.out.println("Some os 3 números inteiros: " + s2);
        System.out.println("Some os 2 números doubles: " + s3);
    }
}
