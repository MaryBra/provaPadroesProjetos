// Padrão Observer serve pra notificar automaticamente quem tá “inscrito” em algo.
// Aqui temos leitores inscritos em tópicos. Quando sai notícia nova, todos recebem notificação.

import java.util.ArrayList;
import java.util.List;

public class Q3 {
        interface Observador {
        void atualizar(String topico, String noticia);
    }

    class Leitor implements Observador {
        private String nome;
        public Leitor(String nome) { this.nome = nome; }

        public void atualizar(String topico, String noticia) {
            System.out.println(nome + " recebeu notícia em [" + topico + "]: " + noticia);
        }
    }

    class Topico {
        private String nome;
        private List<Observador> inscritos = new ArrayList<>();

        public Topico(String nome) { this.nome = nome; }

        public void inscrever(Observador o) {
            inscritos.add(o);
        }

        public void publicar(String noticia) {
            System.out.println("\nNova notícia em " + nome + ": " + noticia);
            for (Observador o : inscritos) {
                o.atualizar(nome, noticia);
            }
        }
    }

}
