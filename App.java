public class App {
    public static void main(String[] args) throws Exception {
        Gato g1 = new Gato();
        g1.nome = "Loopy";
        g1.raca = "Siamês";

        // Criando o objeto do gatinho 2
        Gato g2 = new Gato();
        g2.nome = "Pituxo";
        g2.raca = "Angorá";

        // Limpa a tela de um jeito moderno no Windows, Linux e MacOS
        if (System.getProperty("os.name").contains("Windows")) {
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        } else {
            new ProcessBuilder("clear").inheritIO().start().waitFor();
        }
        
        // Saída de informações
        System.out.println("O gato " + g1.nome + ", da raça " + g1.raca + ", está...");
        g1.dormir();

        System.out.println("O gato " + g2.nome + ", da raça " + g2.raca + ", está...");
        g2.brincar();

        System.out.println("Agora o gato " + g2.nome + ", está...");
        g2.comer();
    }
}
