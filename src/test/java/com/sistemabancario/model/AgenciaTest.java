package com.sistemabancario.model;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;


//Não sabemos porque "new Agencia();" esta dando problema, isso não aconteceu com nenhum dos outros


public class AgenciaTest {
    @Test
    void testR01SetBancoNull() {
        Banco banco = new Banco();
        final Agencia instance = new Agencia(banco);
        assertThrows(NullPointerException.class, () -> instance.Agencia(null));
    }

    @Test
    void testR02SetNumeroNull() {
        Banco banco = new Banco();
        final Agencia instance = new Agencia(banco);
        assertThrows(IllegalArgumentException.class, () -> instance.setNumero(null));
    }

    @Test
    void testR03SetFormatoInvalido() {
        Banco banco = new Banco();
        final Agencia instance = new Agencia(banco);
        assertThrows(IllegalArgumentException.class, () -> instance.setNumero("234-56"));
    }

    @Test
    void testR04SetNumeroInvalido() {
        Banco banco = new Banco();
        final Agencia instance = new Agencia(banco);
        assertThrows(IllegalArgumentException.class, () -> instance.setNumero("1867-8"));
    }
}
