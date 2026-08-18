package Pacote;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TesteCliente {

    private Cliente cliente;
    private String nome;
    private String email;
    private String telefone;

    @BeforeEach
    public void setUp() {
        nome = "Nome do Cliente";
        email = "email@cliente.com";
        telefone = "123456789";
        cliente = new Cliente(nome, email, telefone);
    }

    @Test
    public void testGetNome() {
        assertEquals(nome, cliente.getNome());
    }

    @Test
    public void testSetNome() {
        String novoNome = "Novo Nome";
        cliente.setNome(novoNome);
        assertEquals(novoNome, cliente.getNome());
    }

    @Test
    public void testGetEmail() {
        assertEquals(email, cliente.getEmail());
    }

    @Test
    public void testSetEmail() {
        String novoEmail = "novoemail@cliente.com";
        cliente.setEmail(novoEmail);
        assertEquals(novoEmail, cliente.getEmail());
    }

    @Test
    public void testGetTelefone() {
        assertEquals(telefone, cliente.getTelefone());
    }

    @Test
    public void testSetTelefone() {
        String novoTelefone = "987654321";
        cliente.setTelefone(novoTelefone);
        assertEquals(novoTelefone, cliente.getTelefone());
    }
}

