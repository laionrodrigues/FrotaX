package persistencia;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

public final class ArquivoCSV {
    public static final String SEPARADOR = ";";
    public static final Path PASTA_DADOS = Paths.get("dados");   //caminho pro java ver o endereco dos dados

    private ArquivoCSV() {
    }


    // no metodo abaixo, ele le um arquivo CSV e devolve uma lista em que cada item eh uma linha ja separada pelos campos definidos (pra carro, camionete etc)
    public static List<String[]> ler(Path arquivo){
        List<String[]> linhas = new ArrayList<>();
        if(!Files.exists(arquivo)){
            return linhas;
        }
        try {
            List<String> conteudo = Files.readAllLines(arquivo, StandardCharsets.UTF_8);
            for (int i = 1; i < conteudo.size(); i++) {
                String linha  = conteudo.get(i);
                if(!linha.isBlank()){
                    linhas.add(linha.split(SEPARADOR, -1));
                }
            }
            return linhas;
        } catch (IOException e) {
            throw new UncheckedIOException("Erro ao ler arquivo.", e);
        }
    }


    //grava as linhas e coloca tudo no arquivo csv
    public static void gravar(Path arquivo, String cabecalho, List<String> linhas) {
        try {
            Path pasta = arquivo.toAbsolutePath().getParent();
            Files.createDirectories(pasta);
            Path temporario = pasta.resolve(arquivo.getFileName() + ".tmp");

            List<String> conteudo = new ArrayList<>();
            conteudo.add(cabecalho);
            conteudo.addAll(linhas);
            Files.write(temporario, conteudo, StandardCharsets.UTF_8);
            Files.move(temporario, arquivo, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new UncheckedIOException("Erro ao salvar o arquivo " + arquivo + ".", e);
        }
    }


    // prepara um unico valor
    public static String campo(Object valor) {
        return String.valueOf(valor).replace(SEPARADOR, ",").replace("\n", " ");
    }


    public static String linha(Object... valores) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < valores.length; i++) {
            if (i > 0) {
                sb.append(SEPARADOR);
            }
            sb.append(campo(valores[i]));
        }
        return sb.toString();
    }



}
