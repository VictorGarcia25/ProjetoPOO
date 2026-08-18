package Pacote;

import java.util.Date;

public class Lembrete {
    private Date dataLembrete;
    private String mensagem;

    public Lembrete(Date dataLembrete, String mensagem) {
        this.dataLembrete = dataLembrete;
        this.mensagem = mensagem;
    }

    public Date getDataLembrete() {
        return dataLembrete;
    }

    public void setDataLembrete(Date dataLembrete) {
        this.dataLembrete = dataLembrete;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }
}
