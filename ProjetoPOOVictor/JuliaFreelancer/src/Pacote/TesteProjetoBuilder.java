package Pacote;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Calendar;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class TesteProjetoBuilder {

    private ProjetoBuilder builder;

    @BeforeEach
    public void setUp() {
        builder = new ProjetoBuilder();
    }

    @Test
    public void testSetNome() {
        String nome = "Novo Projeto";
        builder.setNome(nome);
        Projeto projeto = builder.build();
        assertEquals(nome, projeto.getNome());
    }

    @Test
    public void testSetDescricao() {
        String descricao = "Descrição do Novo Projeto";
        builder.setDescricao(descricao);
        Projeto projeto = builder.build();
        assertEquals(descricao, projeto.getDescricao());
    }

    @Test
    public void testAddTarefa() {
        String titulo = "Título da Tarefa";
        String descricao = "Descrição da Tarefa";
        Calendar cal = Calendar.getInstance();
        cal.set(2024, Calendar.SEPTEMBER, 21);
        Date dataEntrega = cal.getTime();
        Tarefa tarefa = new Tarefa(titulo, descricao, dataEntrega);

        builder.addTarefa(tarefa);
        Projeto projeto = builder.build();
        assertNotNull(projeto.getTarefas());
        assertEquals(1, projeto.getTarefas().size());
        assertEquals(titulo, projeto.getTarefas().get(0).getTitulo());
        assertEquals(descricao, projeto.getTarefas().get(0).getDescricao());
        assertEquals(dataEntrega, projeto.getTarefas().get(0).getDataEntrega());
    }

    @Test
    public void testBuild() {
        String nome = "Projeto Completo";
        String descricao = "Descrição Completa";
        builder.setNome(nome).setDescricao(descricao);
        
        String titulo = "Título da Tarefa";
        String descricaoTarefa = "Descrição da Tarefa";
        Calendar cal = Calendar.getInstance();
        cal.set(2024, Calendar.FEBRUARY, 25);
        Date dataEntrega = cal.getTime();
        Tarefa tarefa = new Tarefa(titulo, descricaoTarefa, dataEntrega);
        builder.addTarefa(tarefa);

        Projeto projeto = builder.build();
        
        assertEquals(nome, projeto.getNome());
        assertEquals(descricao, projeto.getDescricao());
        assertNotNull(projeto.getTarefas());
        assertEquals(1, projeto.getTarefas().size());
        assertEquals(titulo, projeto.getTarefas().get(0).getTitulo());
        assertEquals(descricaoTarefa, projeto.getTarefas().get(0).getDescricao());
        assertEquals(dataEntrega, projeto.getTarefas().get(0).getDataEntrega());
    }
}
