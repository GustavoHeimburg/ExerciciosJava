package estudosHeranca;

public class Veiculo {
    protected String nome;
    protected int quantiaRodas;
    protected Boolean precisaCnh;
    protected boolean temParalama;
    protected boolean pagaIPVA;

    public Veiculo(){

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getQuantiaRodas() {
        return quantiaRodas;
    }

    public void setQuantiaRodas(int quantiaRodas) {
        this.quantiaRodas = quantiaRodas;
    }

    public Boolean getPrecisaCnh() {
        return precisaCnh;
    }

    public void setPrecisaCnh(Boolean precisaCnh) {
        this.precisaCnh = precisaCnh;
    }

    public void precisaCnh(){
        if(this.precisaCnh){
            System.out.println("Precisa de Cnh");
        }else {
            System.out.println("Não precisa de Cnh");
        }
    }

}
