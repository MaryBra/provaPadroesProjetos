import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== AVALIAÇÃO DE PADRÕES DE PROJETO ===\n");

        // -------- Q1: Factory Method --------
        System.out.println("Q1 - Factory Method:");
        TransporteCreator creator1 = new TransporteTerrestreCreator();
        Transporte terrestre = creator1.criarTransporte();
        System.out.println("Tarifa terrestre: R$" + terrestre.calcularTarifa(100, 0));

        TransporteCreator creator2 = new TransporteAereoCreator();
        Transporte aereo = creator2.criarTransporte();
        System.out.println("Tarifa aérea: R$" + aereo.calcularTarifa(0, 10));

        TransporteCreator creator3 = new TransporteMaritimoCreator();
        Transporte maritimo = creator3.criarTransporte();
        System.out.println("Tarifa marítima: R$" + maritimo.calcularTarifa(500, 20));

        System.out.println("\n-----------------------------------------");

        // -------- Q2: Abstract Factory --------
        System.out.println("Q2 - Abstract Factory:");
        FabricaPagamento fabricaPix = new FabricaPix();
        fabricaPix.criarProcessador().processar(150);

        FabricaPagamento fabricaCartao = new FabricaCartao();
        fabricaCartao.criarProcessador().processar(320);

        FabricaPagamento fabricaBoleto = new FabricaBoleto();
        fabricaBoleto.criarProcessador().processar(80);

        System.out.println("\n-----------------------------------------");

        // -------- Q3: Observer --------
        System.out.println("Q3 - Observer:");
        Topico tecnologia = new Topico("Tecnologia");
        Topico esportes = new Topico("Esportes");

        Leitor joao = new Leitor("João");
        Leitor maria = new Leitor("Maria");

        tecnologia.inscrever(joao);
        tecnologia.inscrever(maria);
        esportes.inscrever(joao);

        tecnologia.publicar("Novo celular lançado!");
        esportes.publicar("Time X vence campeonato!");

        System.out.println("\n-----------------------------------------");

        // -------- Q4: Decorator --------
        System.out.println("Q4 - Decorator:");
        Relatorio relatorio = new RelatorioBasico();
        relatorio = new RelatorioComEstatisticas(relatorio);
        relatorio = new RelatorioComGrafico(relatorio);
        relatorio = new RelatorioComPDF(relatorio);

        System.out.println(relatorio.gerar());

        System.out.println("\n-----------------------------------------");

        // -------- Q5: Prototype --------
        System.out.println("Q5 - Prototype:");
        Documento modelo = new Documento("Proposta Comercial", "Azul", "Arial");
        modelo.exibir();

        Documento copia = modelo.clone();
        copia.personalizar("Verde", "Calibri");
        copia.exibir();

        System.out.println("\n=== FIM ===");
    }
}