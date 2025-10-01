package domain;

public class Desenvolvedor extends Funcionario {

    private int horasExtras;
    private Double valorHoraExtra;

    public Desenvolvedor(String nome,
                         String matrticula,
                         double salarioBase,
                         int horasExtras,
                         Double valorHoraExtra) {
        super(nome, matricula, salarioBase);
        this.horasExtras = horasExtras;
        this.valorHoraExtra = valorHoraExtra;
    }


@Override
public double calcularSalario() {
//Escopo de variável
double teste = 1.5;

return teste;
}
}
public void registrarhorasExtra(int horasExtra){
this.horasExtra = horasExtra;


