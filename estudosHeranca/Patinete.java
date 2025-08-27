package estudosHeranca;

public class Patinete extends Veiculo{
    private int watts;
    private int kmMedia;

    public Patinete(){

    }

    public int getWatts() {
        return watts;
    }

    public void setWatts(int watts) {
        this.watts = watts;
    }

    public int getKmMedia() {
        return kmMedia;
    }

    public void setKmMedia(int kmMedia) {
        this.kmMedia = kmMedia;
    }

    public void mostrarDados(){
        System.out.println("Nome do Veiculo: " + this.nome + this.kmMedia + this.precisaCnh +  this.watts + this.quantiaRodas);
    }
}
