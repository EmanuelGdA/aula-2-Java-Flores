public class carro {

    // Atributos
    private String cor;
    private String modelo;
    private int ano;

    // Construtor
    public carro(String cor, String modelo, int ano) {
        this.cor = cor;
        this.modelo = modelo;
        this.ano = ano;
    }

    // Métodos
    public void acelerar() {
        System.out.println(modelo + " " + cor + " " + ano + " está acelerando.");
    }

    public void frear() {
        System.out.println(modelo + " " + cor + " " + ano + " está freando.");
    }
}
