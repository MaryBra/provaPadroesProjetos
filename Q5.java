// Prototype é pra quando você quer clonar um objeto já pronto.
// Em vez de criar tudo do zero, você copia um modelo e só muda o que precisa.
// Perfeito pra templates de documentos.

public class Q5 {
    class Documento implements Cloneable {
    private String nome;
    private String cor;
    private String fonte;

    public Documento(String nome, String cor, String fonte) {
        this.nome = nome;
        this.cor = cor;
        this.fonte = fonte;
    }

    public Documento clone() {
        try {
            return (Documento) super.clone();
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }

    public void personalizar(String cor, String fonte) {
        this.cor = cor;
        this.fonte = fonte;
    }

    public void exibir() {
        System.out.println("Documento: " + nome + " | Cor: " + cor + " | Fonte: " + fonte);
    }
}

}
