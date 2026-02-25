public class Main {
    public static void main(String[] args) {
        // Criando um objeto da classe carro
        carro meuCarro = new carro("Vermelho", "Fusca", 1970);
        carro carro1 = new carro("Cinza", "Creta", 2020);

        // Usando os métodos do objeto
        meuCarro.acelerar();
        meuCarro.frear(); 
        carro1.acelerar();
        carro1.frear();
    }
}
