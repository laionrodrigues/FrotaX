package persistencia;

import modelo.Cliente;
import modelo.Locacao;
import modelo.Veiculo;
import service.GerenciadorCliente;
import service.GerenciadorVeiculo;

import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class LocacaoCSV {
    private static final String CABECALHO = "cpfCliente;placaVeiculo;horas;valorTotal;ativa";
    private final Path arquivo;

    public LocacaoCSV() {
        this(ArquivoCSV.PASTA_DADOS.resolve("locacoes.csv"));
    }

    public LocacaoCSV(Path arquivo) {
        this.arquivo = arquivo;
    }

    public List<Locacao> carregar(GerenciadorCliente clientes, GerenciadorVeiculo veiculos) {
        List<Locacao> locacoes = new ArrayList<>();
        for (String[] l : ArquivoCSV.ler(arquivo)) {
            try {
                Cliente cliente = clientes.buscarPorCpf(l[0]);
                Veiculo veiculo = veiculos.buscarPorPlaca(l[1]);
                Locacao locacao = new Locacao(cliente, veiculo, Integer.parseInt(l[2]), new BigDecimal(l[3]));
                if (Boolean.parseBoolean(l[4])) {
                    veiculo.setDisponivel(false);
                } else {
                    locacao.encerrar();
                }
                locacoes.add(locacao);
            } catch (RuntimeException e) {
                System.err.println("Locação ignorada em " + arquivo + ": " + e.getMessage());
            }
        }
        return locacoes;
    }

    public void salvar(List<Locacao> locacoes) {
        List<String> linhas = new ArrayList<>();
        for (Locacao l : locacoes) {
            linhas.add(ArquivoCSV.linha(l.getCliente().getCpf(), l.getVeiculo().getPlaca(),
                    l.getHorasAlugadas(), l.getValorTotal().toPlainString(), l.isAtiva()));
        }
        ArquivoCSV.gravar(arquivo, CABECALHO, linhas);
    }
}
