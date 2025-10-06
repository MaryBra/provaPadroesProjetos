// Aqui usamos Abstract Factory.
// A ideia é ter uma fábrica que cria famílias de objetos relacionados (ex: meios de pagamento).
// Assim, se o sistema quiser trocar de tipo de pagamento, só muda a fábrica.


public class Q2 {
        interface ProcessadorPagamento {
        void processar(double valor);
    }

    interface FabricaPagamento {
        ProcessadorPagamento criarProcessador();
    }

    class CartaoCredito implements ProcessadorPagamento {
        public void processar(double valor) {
            System.out.println("Pagamento de R$" + valor + " processado no Cartão de Crédito.");
        }
    }

    class Boleto implements ProcessadorPagamento {
        public void processar(double valor) {
            System.out.println("Boleto gerado no valor de R$" + valor + ".");
        }
    }

    class Pix implements ProcessadorPagamento {
        public void processar(double valor) {
            System.out.println("Transferência PIX de R$" + valor + " concluída.");
        }
    }

    // fábricas concretas
    class FabricaCartao implements FabricaPagamento {
        public ProcessadorPagamento criarProcessador() {
            return new CartaoCredito();
        }
    }

    class FabricaBoleto implements FabricaPagamento {
        public ProcessadorPagamento criarProcessador() {
            return new Boleto();
        }
    }

    class FabricaPix implements FabricaPagamento {
        public ProcessadorPagamento criarProcessador() {
            return new Pix();
        }
    }

}
