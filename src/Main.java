import personagens.Personagem;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("=== CRIANDO VÁRIOS PERSONAGENS ===");
        Personagem personagem1 = new Personagem("Aragorn", "Preto", 0, 1.88, "Guerreiro", true);
        Personagem personagem2 = new Personagem("Legolas", "Verde", 0, 1.75, "Mago", false);
        Personagem personagem3 = new Personagem("Gandalf", "Cinza", 0, 1.70, "Mago", false);
        Personagem personagem4 = new Personagem("Frodo", "Azul", 0, 1.20, "Mago", true);
        Personagem personagem5 = new Personagem("Gimili", "Vermelho", 0, 1.45, "Mago", false);

        System.out.println("--- Personagem 1 ---");
        personagem1.pular();
        personagem1.atirarFogo();
        personagem1.mostrarInfo();
        System.out.println("------------------------");
        System.out.println("--- Personagem 2 ---");
        personagem2.pular();
        personagem2.atirarFogo();
        personagem2.mostrarInfo();
        System.out.println("------------------------");

        System.out.println("--- Personagem 3 ---");
        personagem3.pular();
        personagem3.atirarFogo();
        personagem3.mostrarInfo();
        System.out.println("------------------------");
        System.out.println("--- Personagem 4 ---");
        personagem4.pular();
        personagem4.atirarFogo();
        personagem4.mostrarInfo();
        System.out.println("------------------------");
        System.out.println("--- Personagem 5 ---");
        personagem5.pular();
        personagem5.atirarFogo();
        personagem5.mostrarInfo();
    }
}
