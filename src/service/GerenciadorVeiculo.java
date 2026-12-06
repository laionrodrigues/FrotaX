package service;

import interfaces.Repositorio;
import modelo.Veiculo;
import persistencia.VeiculoCSV;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GerenciadorVeiculo implements Repositorio<Veiculo> {
    private final List<Veiculo> veiculos = new ArrayList<>();
    private final VeiculoCSV arquivo;
    private int proximoId = 1;

    public GerenciadorVeiculo() {
        this(new VeiculoCSV());
    }

    public GerenciadorVeiculo(VeiculoCSV arquivo) {
        this.arquivo = arquivo;
        for (Veiculo v : arquivo.carregar()) {
            veiculos.add(v);
            proximoId = Math.max(proximoId, v.getId() + 1);
        }
    }

    public void adicionarVeiculo(Veiculo veiculo) {
        if (veiculo == null) {
            throw new IllegalArgumentException("Veículo inexistente.");
        }
        if (buscarPorPlaca(veiculo.getPlaca()) != null) {
            throw new IllegalArgumentException("Já existe um veículo cadastrado com a placa " + veiculo.getPlaca() + ".");
        }
        veiculo.setId(proximoId++);
        veiculos.add(veiculo);
        arquivo.salvar(veiculos);
    }

    public Veiculo buscarPorPlaca(String placa) {
        if (placa == null) {
            return null;
        }
        for (Veiculo v : veiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa.strip())) {
                return v;
            }
        }
        return null;
    }
    public void removerVeiculo(Veiculo veiculo) {
        if (veiculo == null) {
            throw new IllegalArgumentException("Veículo inexistente.");
        }
        if (veiculos.remove(veiculo)) {
            arquivo.salvar(veiculos);
        }
    }

    public List<Veiculo> listarVeiculos() {
        return Collections.unmodifiableList(veiculos);
    }

    @Override
    public void adicionar(Veiculo veiculo) {
        adicionarVeiculo(veiculo);
    }

    @Override
    public void remover(Veiculo veiculo) {
        removerVeiculo(veiculo);
    }

    @Override
    public List<Veiculo> listar() {
        return listarVeiculos();
    }
}
