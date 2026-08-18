package Pacote;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TesteGerenciadorDeProjetos {
    private GerenciadorDeProjetos gerenciador;

    @BeforeEach
    public void setUp() {
        gerenciador = new GerenciadorDeProjetos();
    }

    @Test
    public void testCriarProjeto() {
        gerenciador.criarProjeto("Projeto A", "Descrição do Projeto A");
        List<Projeto> projetos = gerenciador.visualizarProjetos();
        assertEquals(1, projetos.size());
        assertEquals("Projeto A", projetos.get(0).getNome());
        assertEquals("Descrição do Projeto A", projetos.get(0).getDescricao());
    }

    @Test
    public void testAtualizarProjeto() {
        gerenciador.criarProjeto("Projeto A", "Descrição do Projeto A");
        Projeto projeto = gerenciador.visualizarProjetos().get(0);
        gerenciador.atualizarProjeto(projeto, "Projeto B", "Descrição do Projeto B");
        assertEquals("Projeto B", projeto.getNome());
        assertEquals("Descrição do Projeto B", projeto.getDescricao());
    }

    @Test
    public void testRemoverProjeto() {
        gerenciador.criarProjeto("Projeto A", "Descrição do Projeto A");
        Projeto projeto = gerenciador.visualizarProjetos().get(0);
        gerenciador.removerProjeto(projeto);
        assertTrue(gerenciador.visualizarProjetos().isEmpty());
    }

    @Test
    public void testCriarTarefa() {
        gerenciador.criarProjeto("Projeto A", "Descrição do Projeto A");
        Projeto projeto = gerenciador.visualizarProjetos().get(0);
        Calendar cal = Calendar.getInstance();
        cal.set(2024, Calendar.AUGUST, 30);
        Date dataEntrega = cal.getTime();
        gerenciador.criarTarefa(projeto, "Tarefa 1", "Descrição da Tarefa 1", dataEntrega);
        List<Tarefa> tarefas = projeto.getTarefas();
        assertEquals(1, tarefas.size());
        assertEquals("Tarefa 1", tarefas.get(0).getTitulo());
        assertEquals("Descrição da Tarefa 1", tarefas.get(0).getDescricao());
        assertEquals(dataEntrega, tarefas.get(0).getDataEntrega());
    }

    @Test
    public void testAtualizarTarefa() {
        gerenciador.criarProjeto("Projeto A", "Descrição do Projeto A");
        Projeto projeto = gerenciador.visualizarProjetos().get(0);
        Calendar cal = Calendar.getInstance();
        cal.set(2024, Calendar.JUNE, 30);
        Date dataEntrega = cal.getTime();
        gerenciador.criarTarefa(projeto, "Tarefa 1", "Descrição da Tarefa 1", dataEntrega);
        Tarefa tarefa = projeto.getTarefas().get(0);
        cal.set(2024, Calendar.JULY, 15);
        Date novaDataEntrega = cal.getTime();
        gerenciador.atualizarTarefa(tarefa, "Tarefa 2", "Descrição da Tarefa 2", novaDataEntrega);
        assertEquals("Tarefa 2", tarefa.getTitulo());
        assertEquals("Descrição da Tarefa 2", tarefa.getDescricao());
        assertEquals(novaDataEntrega, tarefa.getDataEntrega());
    }

    @Test
    public void testRemoverTarefa() {
        gerenciador.criarProjeto("Projeto A", "Descrição do Projeto A");
        Projeto projeto = gerenciador.visualizarProjetos().get(0);
        Calendar cal = Calendar.getInstance();
        cal.set(2024, Calendar.JUNE, 30);
        Date dataEntrega = cal.getTime();
        gerenciador.criarTarefa(projeto, "Tarefa 1", "Descrição da Tarefa 1", dataEntrega);
        Tarefa tarefa = projeto.getTarefas().get(0);
        gerenciador.removerTarefa(projeto, tarefa);
        assertTrue(projeto.getTarefas().isEmpty());
    }

    @Test
    public void testAdicionarCliente() {
        gerenciador.adicionarCliente("Cliente 1", "cliente1@example.com", "123456789");
        List<Cliente> clientes = gerenciador.visualizarClientes();
        assertEquals(1, clientes.size());
        assertEquals("Cliente 1", clientes.get(0).getNome());
        assertEquals("cliente1@example.com", clientes.get(0).getEmail());
        assertEquals("123456789", clientes.get(0).getTelefone());
    }

    @Test
    public void testAtualizarCliente() {
        gerenciador.adicionarCliente("Cliente 1", "cliente1@example.com", "123456789");
        Cliente cliente = gerenciador.visualizarClientes().get(0);
        gerenciador.atualizarCliente(cliente, "Cliente 2", "cliente2@example.com", "987654321");
        assertEquals("Cliente 2", cliente.getNome());
        assertEquals("cliente2@example.com", cliente.getEmail());
        assertEquals("987654321", cliente.getTelefone());
    }

    @Test
    public void testRemoverCliente() {
        gerenciador.adicionarCliente("Cliente 1", "cliente1@example.com", "123456789");
        Cliente cliente = gerenciador.visualizarClientes().get(0);
        gerenciador.removerCliente(cliente);
        assertTrue(gerenciador.visualizarClientes().isEmpty());
    }
}
