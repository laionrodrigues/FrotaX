package service;

import interfaces.Repositorio;
import modelo.Cliente;
import persistencia.ClienteCSV;

import java.util.ArrayList;
import java.util.List;

public class GerenciadorCliente implements Repositorio<Cliente> {
    private final List<Cliente> clientes = new ArrayList<>();
    private final ClienteCSV arquivo;
    private int proximoId = 1;

    public GerenciadorCliente() {
        this(new ClienteCSV());
    }

    public GerenciadorCliente(ClienteCSV arquivo) {
        this.arquivo = arquivo;
        for (Cliente c : arquivo.carregar()) {
            clientes.add(c);
            proximoId = Math.max(proximoId, c.getId() + 1);
        }
    }

    public void adicionarCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente inexistente.");
        }
        if (buscarPorCpf(cliente.getCpf()) != null) {
            throw new IllegalArgumentException("Já existe um cliente com esse CPF.");
        }
        if (buscarPorCnh(cliente.getCnh()) != null) {
            throw new IllegalArgumentException("Já existe um cliente com essa CNH.");
        }
        cliente.setId(proximoId++);
        clientes.add(cliente);
        arquivo.salvar(clientes);
    }

    public void removerCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente inexistente.");
        }
        if (clientes.remove(cliente)) {
            arquivo.salvar(clientes);
        }
    }

    public Cliente buscarPorCpf(String cpf) {
        if (cpf == null) {
            throw new IllegalArgumentException("CPF inválido!");
        }
        String cpfLimpo = cpf.replace(".", "").replace("-", "");
        for (Cliente cliente : clientes) {
            if (cliente.getCpf().equals(cpfLimpo)) {
                return cliente;
            }
        }
        return null;
    }
    
    public Cliente buscarPorCnh(String cnh) {
        if (cnh == null) {
            throw new IllegalArgumentException("CPF inválido!");
        }
        for (Cliente cliente : clientes) {
            if (cliente.getCnh().equals(cnh)) {
                return cliente;
            }
        }
        return null;
    }

    public List<Cliente> listarClientes() {
        return List.copyOf(clientes);
    }

    @Override
    public void adicionar(Cliente cliente) {
        adicionarCliente(cliente);
    }

    @Override
    public void remover(Cliente cliente) {
        removerCliente(cliente);
    }

    @Override
    public List<Cliente> listar() {
        return listarClientes();
    }
}
