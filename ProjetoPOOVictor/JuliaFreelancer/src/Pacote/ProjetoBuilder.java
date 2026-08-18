package Pacote;

public class ProjetoBuilder {
    private Projeto projeto;

    public ProjetoBuilder() {
        this.projeto = new Projeto("", "");
    }

    public ProjetoBuilder setNome(String nome) {
        projeto.setNome(nome);
        return this;
    }

    public ProjetoBuilder setDescricao(String descricao) {
        projeto.setDescricao(descricao);
        return this;
    }

    public ProjetoBuilder addTarefa(Tarefa tarefa) {
        projeto.adicionarTarefa(tarefa);
        return this;
    }

    public Projeto build() {
        return this.projeto;
    }
}

