public class App {
    public static void main(String[] args) {

        Banco banco = new Banco("Kakarotto", new ContaCorrente(), "Gohan", new ContaCorrente(), "Goten", new ContaCorrente());
        banco.creditar("Kakarotto", 1000.0);
        System.out.println("Saldo da Conta de Kakarotto antes da transferência: R$" + banco.getSaldo("Kakarotto"));
        System.out.println("Saldo da Conta de Gohan antes da transferência: R$" + banco.getSaldo("Gohan"));
        System.out.println("Transferindo 500 para Gohan...");
        banco.transferir("Kakarotto", "Gohan", 500.0);
        System.out.println("Saldo da Conta de Kakarotto após a transferência: R$" + banco.getSaldo("Kakarotto"));
        System.out.println("Saldo da Conta de Gohan após transferência: R$" + banco.getSaldo("Gohan"));
    }
}
