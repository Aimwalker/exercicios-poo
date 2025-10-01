package domain;

public class SistemaRH {
    public static void main(String[] args) {
        System.out.println("=== FOLHA DE PAGAMENTO ===");
        double totalFolha = 0;

        for (Funcionario func : funcionarios) {
            func.exibirDados();
            totalFolha += func.calcularSalario();
            System.out.println("---");
        }

        System.out.println("TOTAL DA FOLHA: R$ " + totalFolha);

        // Demonstração de polimorfismo
        System.out.println("\n=== DEMONSTRAÇÃO DE POLIMORFISMO ===");
        for (Funcionario func : funcionarios) {
            System.out.println(func.getNome() + " > Salário: R$ " + func.calcularSalario());
        }
    }
}
