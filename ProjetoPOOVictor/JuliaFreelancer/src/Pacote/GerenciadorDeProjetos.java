package Pacote;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class GerenciadorDeProjetos {
    private List<Projeto> projetos;
    private List<Cliente> clientes;

    public GerenciadorDeProjetos() {
        this.projetos = new ArrayList<>();
        this.clientes = new ArrayList<>();
    }


    public void criarProjeto(String nome, String descricao) {
        Projeto projeto = new Projeto(nome, descricao);
        projetos.add(projeto);
    }

    public void atualizarProjeto(Projeto projeto, String nome, String descricao) {
        projeto.setNome(nome);
        projeto.setDescricao(descricao);
    }

    public void removerProjeto(Projeto projeto) {
        projetos.remove(projeto);
    }

    public void criarTarefa(Projeto projeto, String titulo, String descricao, Date dataEntrega) {
        Tarefa tarefa = new Tarefa(titulo, descricao, dataEntrega);
        projeto.adicionarTarefa(tarefa);
    }

    public void atualizarTarefa(Tarefa tarefa, String titulo, String descricao, Date dataEntrega) {
        tarefa.setTitulo(titulo);
        tarefa.setDescricao(descricao);
        tarefa.setDataEntrega(dataEntrega);
    }

    public void removerTarefa(Projeto projeto, Tarefa tarefa) {
        projeto.removerTarefa(tarefa);
    }

    public void definirLembrete(Tarefa tarefa, Date dataLembrete, String mensagem) {
        Lembrete lembrete = new Lembrete(dataLembrete, mensagem);
        tarefa.setLembrete(lembrete);
    }

    public List<Projeto> visualizarProjetos() {
        return projetos;
    }


    public void adicionarCliente(String nome, String email, String telefone) {
        Cliente cliente = new Cliente(nome, email, telefone);
        clientes.add(cliente);
    }

    public void removerCliente(Cliente cliente) {
        clientes.remove(cliente);
    }

    public void atualizarCliente(Cliente cliente, String nome, String email, String telefone) {
        cliente.setNome(nome);
        cliente.setEmail(email);
        cliente.setTelefone(telefone);
    }

    public List<Cliente> visualizarClientes() {
        return clientes;
    }
}
