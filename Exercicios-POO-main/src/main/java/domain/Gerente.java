package domain;

public class Gerente extends Funcionario {

    public double getBonusPerformace() {
        return BonusPerformace;
    }

    public void setBonusPerformace(double bonusPerformace) {
        this.bonusPerformace;
    }

    public double getComissao() {
        return comissao;
    }

    public void setComissao(double comissao) {
        this.comissao = comissao;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + BonusPerformace * comissao;

    }

}
