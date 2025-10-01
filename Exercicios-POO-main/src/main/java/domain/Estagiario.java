package domain;

public class Estagiario extends Funcionario{
    public Estagiario(String nome,
   Double valorHoraTrabalhada) {

    public Estagiario(String nome,String matricula, Double valorHoraTrabalhada){    }}

    super(nome, matricula,int SalarioBase:0.0);
    this.valorHoraTrabalhada = valorHoraTrabalho;
    this.horasTrabalhadas = 0;
}
public void registrarHoras(int horasTrabalhadas) {
     this.horasTrabalhadas += horasTrabalhadas;
}