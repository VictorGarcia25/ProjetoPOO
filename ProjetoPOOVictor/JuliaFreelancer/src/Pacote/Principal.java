package Pacote;

import java.util.Date;
import java.util.List;
import java.util.Calendar;

public class Principal {
    public static void main(String[] args) {
        GerenciadorDeProjetos gerenciador = new GerenciadorDeProjetos();

        
        gerenciador.criarProjeto("Projeto A", "Descrição do Projeto A");
        System.out.println("Projeto criado: Projeto A");

        
        List<Projeto> projetos = gerenciador.visualizarProjetos();
        for (Projeto projeto : projetos) {
            System.out.println("Projeto: " + projeto.getNome() + ", Descrição: " + projeto.getDescricao());
        }

        
        Projeto projeto = projetos.get(0);
        Calendar cal = Calendar.getInstance();
        cal.set(2024, Calendar.JUNE, 30);
        Date dataEntrega = cal.getTime();
        gerenciador.criarTarefa(projeto, "Tarefa 1", "Descrição da Tarefa 1", dataEntrega);
        System.out.println("Tarefa criada: Tarefa 1");

        
        List<Tarefa> tarefas = projeto.getTarefas();
        for (Tarefa tarefa : tarefas) {
            System.out.println("Tarefa: " + tarefa.getTitulo() + ", Descrição: " + tarefa.getDescricao() + ", Data de Entrega: " + tarefa.getDataEntrega());
        }

        
        gerenciador.adicionarCliente("Cliente 1", "cliente1@example.com", "123456789");
        System.out.println("Cliente adicionado: Cliente 1");

       
        List<Cliente> clientes = gerenciador.visualizarClientes();
        for (Cliente cliente : clientes) {
            System.out.println("Cliente: " + cliente.getNome() + ", Email: " + cliente.getEmail() + ", Telefone: " + cliente.getTelefone());
        }

        
        Cliente cliente = clientes.get(0);
        gerenciador.atualizarCliente(cliente, "Cliente 1 Atualizado", "cliente1atualizado@example.com", "987654321");
        System.out.println("Cliente atualizado: " + cliente.getNome());

        
        Tarefa tarefa = tarefas.get(0);
        gerenciador.removerTarefa(projeto, tarefa);
        System.out.println("Tarefa removida: " + tarefa.getTitulo());

        
        gerenciador.removerCliente(cliente);
        System.out.println("Cliente removido: " + cliente.getNome());

        
        gerenciador.removerProjeto(projeto);
        System.out.println("Projeto removido: " + projeto.getNome());
    }
}
