package Pacote;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Calendar;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TesteLembrete {

    private Lembrete lembrete;
    private Date dataLembrete;
    private String mensagem;

    @BeforeEach
    public void setUp() {
        Calendar cal = Calendar.getInstance();
        cal.set(2024, Calendar.JUNE, 30);
        dataLembrete = cal.getTime();
        mensagem = "Lembrete de teste";
        lembrete = new Lembrete(dataLembrete, mensagem);
    }

    @Test
    public void testGetDataLembrete() {
        assertEquals(dataLembrete, lembrete.getDataLembrete());
    }

    @Test
    public void testSetDataLembrete() {
        Calendar cal = Calendar.getInstance();
        cal.set(2024, Calendar.JULY, 15);
        Date novaDataLembrete = cal.getTime();
        lembrete.setDataLembrete(novaDataLembrete);
        assertEquals(novaDataLembrete, lembrete.getDataLembrete());
    }

    @Test
    public void testGetMensagem() {
        assertEquals(mensagem, lembrete.getMensagem());
    }

    @Test
    public void testSetMensagem() {
        String novaMensagem = "Nova mensagem de lembrete";
        lembrete.setMensagem(novaMensagem);
        assertEquals(novaMensagem, lembrete.getMensagem());
    }
}

