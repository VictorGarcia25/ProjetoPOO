package Pacote;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Calendar;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TesteProjeto {

    private Projeto projeto;
    private String nome;
    private String descricao;

    @BeforeEach
    public void setUp() {
        nome = "Nome do Projeto";
        descricao = "Descrição do Projeto";
        projeto = new Projeto(nome, descricao);
    }

    @Test
    public void testGetNome() {
        assertEquals(nome, projeto.getNome());
    }

    @Test
    public void testSetNome() {
        String novoNome = "Novo Nome";
        projeto.setNome(novoNome);
        assertEquals(novoNome, projeto.getNome());
    }

    @Test
    public void testGetDescricao() {
        assertEquals(descricao, projeto.getDescricao());
    }

    @Test
    public void testSetDescricao() {
        String novaDescricao = "Nova Descrição";
        projeto.setDescricao(novaDescricao);
        assertEquals(novaDescricao, projeto.getDescricao());
    }

    @Test
    public void testAdicionarTarefa() {
        String titulo = "Título da Tarefa";
        String descricaoTarefa = "Descrição da Tarefa";
        Calendar cal = Calendar.getInstance();
        cal.set(2024, Calendar.APRIL, 7);
        Date dataEntrega = cal.getTime();
        Tarefa tarefa = new Tarefa(titulo, descricaoTarefa, dataEntrega);

        projeto.adicionarTarefa(tarefa);
        assertEquals(1, projeto.getTarefas().size());
        assertTrue(projeto.getTarefas().contains(tarefa));
    }

    @Test
    public void testRemoverTarefa() {
        String titulo = "Título da Tarefa";
        String descricaoTarefa = "Descrição da Tarefa";
        Calendar cal = Calendar.getInstance();
        cal.set(2024, Calendar.APRIL, 7);
        Date dataEntrega = cal.getTime();
        Tarefa tarefa = new Tarefa(titulo, descricaoTarefa, dataEntrega);

        projeto.adicionarTarefa(tarefa);
        assertEquals(1, projeto.getTarefas().size());
        projeto.removerTarefa(tarefa);
        assertEquals(0, projeto.getTarefas().size());
        assertTrue(!projeto.getTarefas().contains(tarefa));
    }
}

