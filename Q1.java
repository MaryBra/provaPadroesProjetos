// Cada tipo de transporte tem sua própria “fábrica” que sabe como criar o cálculo da tarifa.
// O código principal não precisa saber como o cálculo é feito — ele só pede pra fábrica criar.
// Isso ajuda se amanhã surgir outro tipo de transporte (tipo trem, drone, etc), é só criar outra fábrica.

public class Q1 {
    
    // interface comum pra todos os transportes
    interface Transporte {
        double calcularTarifa(double distancia, double peso);
    }

    // Implementações concretas de transporte
    class TransporteTerrestre implements Transporte {
        public double calcularTarifa(double distancia, double peso) {
            // Exemplo simples de cálculo
            return 10 + distancia * 0.5;
        }
    }

    class TransporteAereo implements Transporte {
        public double calcularTarifa(double distancia, double peso) {
            // Aqui peso é mais importante que distância
            return 50 + peso * 3;
        }
    }

    class TransporteMaritimo implements Transporte {
        public double calcularTarifa(double distancia, double peso) {
            // Mistura os dois fatores
            return 20 + distancia * 0.2 + peso * 1.5;
        }
    }

    // Creator (classe base com o Factory Method)
    abstract class TransporteCreator {
        public abstract Transporte criarTransporte();
    }

    // Fábricas concretas
    class TransporteTerrestreCreator extends TransporteCreator {
        public Transporte criarTransporte() {
            return new TransporteTerrestre();
        }
    }

    class TransporteAereoCreator extends TransporteCreator {
        public Transporte criarTransporte() {
            return new TransporteAereo();
        }
    }

    class TransporteMaritimoCreator extends TransporteCreator {
        public Transporte criarTransporte() {
            return new TransporteMaritimo();
        }
    }


}
