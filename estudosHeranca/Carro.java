package estudosHeranca;

public class Carro extends Veiculo{
    private boolean ignicaoLigada;
    private String tipoMotor;

    public Carro(){

    }

    public boolean isIgnicaoLigada() {
        return ignicaoLigada;
    }

    public void setIgnicaoLigada(boolean ignicaoLigada) {
        this.ignicaoLigada = ignicaoLigada;
    }

    public String getTipoMotor() {
        return tipoMotor;
    }

    public void setTipoMotor(String tipoMotor) {
        this.tipoMotor = tipoMotor;
    }

    public void mostrarDados(){
        System.out.println("Nome do Veiculo: " + this.nome + this.ignicaoLigada + this.precisaCnh +  this.tipoMotor + this.quantiaRodas);
    }
}
