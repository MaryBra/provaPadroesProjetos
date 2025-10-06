// Decorator é bom quando você quer ir “empilhando” funcionalidades.
// Aqui o relatório começa básico, e depois a gente pode adicionar estatísticas, gráficos, PDF, etc.
// Tudo sem mexer na classe original.

public class Q4 {
    interface Relatorio {
    String gerar();
}

class RelatorioBasico implements Relatorio {
    public String gerar() {
        return "Relatório de Vendas - Conteúdo básico";
    }
}

// Decorator genérico
abstract class RelatorioDecorator implements Relatorio {
    protected Relatorio wrap;
    public RelatorioDecorator(Relatorio wrap) {
        this.wrap = wrap;
    }
    public String gerar() {
        return wrap.gerar();
    }
}

class RelatorioComEstatisticas extends RelatorioDecorator {
    public RelatorioComEstatisticas(Relatorio wrap) { super(wrap); }

    public String gerar() {
        return super.gerar() + "\n+ Estatísticas de vendas adicionadas";
    }
}

class RelatorioComGrafico extends RelatorioDecorator {
    public RelatorioComGrafico(Relatorio wrap) { super(wrap); }

    public String gerar() {
        return super.gerar() + "\n+ Gráfico de desempenho adicionado";
    }
}

class RelatorioComPDF extends RelatorioDecorator {
    public RelatorioComPDF(Relatorio wrap) { super(wrap); }

    public String gerar() {
        return super.gerar() + "\n+ Exportado para PDF";
    }
}
}
