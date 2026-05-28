package personagens;

public class Personagem {
    private String nome;
    private String cor;
    private int quantidadeDeCogumelos;
    private double altura;
    private String tipoFisico;
    private Boolean possuiBigode;

    public Personagem(
            String nome,
            String cor,
            int quantidadeDeCogumelos,
            double altura,
            String tipoFisico,
            Boolean possuiBigode) {
        this.nome = nome;
        this.cor = cor;
        this.quantidadeDeCogumelos = quantidadeDeCogumelos;
        this.altura = altura;
        this.tipoFisico = tipoFisico;
        this.possuiBigode = possuiBigode;
    }

    public void pular() {
        System.out.println(this.nome + " " + "pulos!");
    }

    public void mostrarInfo() {
        System.out.println("Nome: " + this.nome);
        System.out.println("cor: " + this.cor);
        System.out.println("quantidadeDeCogumelos: " + this.quantidadeDeCogumelos);
        System.out.println("altura: " + this.altura);
        System.out.println("tipoFisico: " + this.tipoFisico);

        if (possuiBigode) {
            System.out.println("Possui bigode: Sim");
        } else {
            System.out.println("Possui bigode: Não");
        }
    }

    public void atirarFogo() {
        System.out.println(this.nome + "atirou fogo!");
    }
}
