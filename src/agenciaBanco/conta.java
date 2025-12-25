package agenciaBanco;

public class conta {

    //Atributos
    private String nome;
    private double saldo;
    private double chequeE;
    private double creditos;
    private boolean especial;

    //Construtor
    public conta( String nome, double saldo, boolean especial) {
        setNome(nome);
        setSaldo(saldo);
        setEspecial(especial);
        limiteCheque();
    }

    //Metodos especiais
    private void limiteCheque(){
        if(this.saldo <= 500.00 && this.especial == true){
            setCheque(50.00);
        } else{
            setCheque(getSaldo() / 2);
        }

        setCredito(creditos);
    }

    //Metodos de acesso
    public void setNome(String nome) {
        this.nome = nome;
    }


    public String getNome() {
        return this.nome;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getSaldo() {
        return this.saldo;
    }

    public double getCheque() {
        return this.chequeE;
    }

    public void setCheque(double cheque) {
        this.chequeE = cheque;
    }

    public void setCredito(double creditos) {
        this.creditos = creditos;
    }

    public double getCredito() {
        return this.creditos;
    }

    public void setEspecial(boolean especial) {
        this.especial = especial;
    }

    public boolean getEspecial() {
        return this.especial;
    }
    
}
