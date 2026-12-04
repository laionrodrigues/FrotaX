package persistencia;

import modelo.Cliente;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ClienteCSV {
    private static final String CABECALHO = "id;nome;sobrenome;dataNascimento;cpf;cnh"; //pega ops atributos definidos no cliente
    private final Path arquivo;

    public ClienteCSV(){
        this(ArquivoCSV.PASTA_DADOS.resolve("clientes.csv"));
    }

    public ClienteCSV(Path arquivo) {
        this.arquivo = arquivo;
    }


    //cria uma lista vazia de clientes, coloca oque foi recebido nela, e guarda
    public List<Cliente> carregar(){
        List<Cliente> clientes = new ArrayList<>();
        for (String[] c : ArquivoCSV.ler(arquivo)) {
            try{
                Cliente cliente = new Cliente(c[1], c[2], LocalDate.parse(c[3]), c[4], c[5]);
                cliente.setId(Integer.parseInt(c[0]));
                clientes.add(cliente);
            } catch (RuntimeException e){
                System.err.println("Cliente ignorado em " + arquivo + ": " + e.getMessage());
            }
        } return clientes;
    }


    //cria uma lista de textos, grava e salva
    public void salvar(List<Cliente> clientes) {
        List<String> linhas = new ArrayList<>();
        for (Cliente c : clientes) {
            linhas.add(ArquivoCSV.linha(c.getId(), c.getNome(), c.getSobrenome(),
                    c.getDataNascimento(), c.getCpf(), c.getCnh()));
        }
        ArquivoCSV.gravar(arquivo, CABECALHO, linhas);
    }
}
