package service;

import modelo.Veiculo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GerenciadorVeiculo {
    private final List<Veiculo> veiculos = new ArrayList();
    private int proximoId = 1;

    public void adicionarVeiculo(Veiculo veiculo) {
        if (veiculo == null) {
            throw new IllegalArgumentException("Veículo inexistente.");
        }
        veiculo.setId(proximoId++);
        veiculos.add(veiculo);
    }

    public void removerVeiculo(Veiculo veiculo) {
        if (veiculo == null) {
            throw new IllegalArgumentException("Veículo inexistente.");
        }
        veiculos.remove(veiculo);
    }

    public List<Veiculo> listarVeiculos() {
        return Collections.unmodifiableList(veiculos);
    }
}
