package Pacote;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Calendar;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TesteTarefa {

    private Tarefa tarefa;
    private String titulo;
    private String descricao;
    private Date dataEntrega;

    @BeforeEach
    public void setUp() {
        titulo = "Título da Tarefa";
        descricao = "Descrição da Tarefa";
        Calendar cal = Calendar.getInstance();
        cal.set(2024, Calendar.JUNE, 22);
        dataEntrega = cal.getTime();
        tarefa = new Tarefa(titulo, descricao, dataEntrega);
    }

    @Test
    public void testGetTitulo() {
        assertEquals(titulo, tarefa.getTitulo());
    }

    @Test
    public void testSetTitulo() {
        String novoTitulo = "Novo Título";
        tarefa.setTitulo(novoTitulo);
        assertEquals(novoTitulo, tarefa.getTitulo());
    }

    @Test
    public void testGetDescricao() {
        assertEquals(descricao, tarefa.getDescricao());
    }

    @Test
    public void testSetDescricao() {
        String novaDescricao = "Nova Descrição";
        tarefa.setDescricao(novaDescricao);
        assertEquals(novaDescricao, tarefa.getDescricao());
    }

    @Test
    public void testGetDataEntrega() {
        assertEquals(dataEntrega, tarefa.getDataEntrega());
    }

    @Test
    public void testSetDataEntrega() {
        Calendar cal = Calendar.getInstance();
        cal.set(2024, Calendar.JULY, 11);
        Date novaDataEntrega = cal.getTime();
        tarefa.setDataEntrega(novaDataEntrega);
        assertEquals(novaDataEntrega, tarefa.getDataEntrega());
    }

    @Test
    public void testGetLembrete() {
        Lembrete lembrete = new Lembrete(dataEntrega, "Lembrete de teste");
        tarefa.setLembrete(lembrete);
        assertEquals(lembrete, tarefa.getLembrete());
    }

    @Test
    public void testSetLembrete() {
        Lembrete novoLembrete = new Lembrete(dataEntrega, "Novo Lembrete");
        tarefa.setLembrete(novoLembrete);
        assertEquals(novoLembrete, tarefa.getLembrete());
    }
}
