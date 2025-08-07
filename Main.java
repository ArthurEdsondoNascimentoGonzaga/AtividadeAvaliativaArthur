public class Main {
   
    static class Pessoa {
        String nome;
        int idade;

        Pessoa(String nome, int idade) {
            this.nome = nome;
            this.idade = idade;
        }
    }
    public static void main(String[] args) {
       
        Pessoa[] pessoas = new Pessoa[5];
        pessoas[0] = new Pessoa("Arthur", 22);
        pessoas[1] = new Pessoa("João Paulo", 17);
        pessoas[2] = new Pessoa("Douglas", 30);
        pessoas[3] = new Pessoa("Higor", 16);
        pessoas[4] = new Pessoa("Pedro Bispo", 25);

        int somaIdades = 0;
        int quantidade = pessoas.length;

        for (int i = 0; i < pessoas.length; i++) {
            Pessoa p = pessoas[i];
            
            somaIdades += p.idade;
            
            if (p.idade > 18) {
                System.out.println(p.nome + " é maior de 18 anos.");
            }
        }

        double media = (double) somaIdades / quantidade;
        System.out.println("A média das idades é: " + media);
    }
}