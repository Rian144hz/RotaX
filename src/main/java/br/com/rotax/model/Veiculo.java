package main.java.br.com.rotax.model;


public class Veiculo {
    private String placa;

    public Veiculo(String placa) {
        this.placa = placa;
    }
    public String getPlaca() {
        return placa; }

    public void darPartida() {
        System.out.println("Motor ligado..."); }
}