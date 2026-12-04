package persistencia;

import modelo.*;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class VeiculoCSV {
    public static final String CABECALHO = "id;tipo;placa;marca;modelo;anoFabricacao";
    private final Path arquivo;

    public VeiculoCSV(){
        this(ArquivoCSV.PASTA_DADOS.resolve("veiculos.csv"));    }

    public VeiculoCSV(Path arquivo) {
        this.arquivo = arquivo;
    }


    //essa classe se diferencia pq tem varios tipos de veiculos, ja cliente tem apenas 1
    private Veiculo criar(String tipo, String placa, String marca, String modelo, int ano){
        switch (tipo.toLowerCase()){
            case "carro":
                return new Carro(placa, tipo, marca, modelo, ano);
            case "moto":
                return new Moto(placa, tipo, marca, modelo, ano);
            case "camionete":
                return new Camionete(placa, tipo, marca, modelo, ano);
            case "caminhão":
                return new Caminhao(placa, tipo, marca, modelo, ano);
            default:
                throw new IllegalArgumentException("Tipo desconhecido: " + tipo);
        }
    }


    //msm coisa do public List<Cliente> carregar()
    public List<Veiculo> carregar(){
        List<Veiculo> veiculos = new ArrayList<>();
        for (String[] v : ArquivoCSV.ler(arquivo)) {
            try{
                Veiculo veiculo = criar(v[1], v[2], v[3], v[4], Integer.parseInt(v[5]));
                veiculo.setId(Integer.parseInt(v[0]));
                veiculos.add(veiculo);
            } catch (RuntimeException e){
                System.err.println("Veiculo ignorado em " + arquivo + ": " + e.getMessage());
            }
        } return veiculos;
    }

    //mesma coisa do public void salvar(List<Cliente> clientes)
    public void salvar(List<Veiculo> veiculos) {
        List<String> linhas = new ArrayList<>();
        for (Veiculo v : veiculos) {
            linhas.add(ArquivoCSV.linha(v.getId(), v.getTipo(), v.getPlaca(),
                    v.getMarca(), v.getModelo(), v.getAnoFabricacao()));
        }
        ArquivoCSV.gravar(arquivo, CABECALHO, linhas);
    }
}
