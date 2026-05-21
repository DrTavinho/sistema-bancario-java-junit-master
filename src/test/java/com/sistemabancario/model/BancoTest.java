package com.sistemabancario.model;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class BancoTest {
    
    @Test
    void testR00SetNumeroNull() {
        final Banco instance = new Banco();
        assertThrows(NullPointerException.class, () -> instance.setNumero(null));
    }

    @Test
    void testR00SetNumeroTamanhoInvalido() {
        final Banco instance = new Banco();
        assertThrows(IllegalArgumentException.class, () -> instance.setNumero("03"));
    }

    @Test
    void testR00SetNumeroInvalido() {
        final Banco instance = new Banco();
        assertThrows(IllegalArgumentException.class, () -> instance.setNumero("03z"));
    }

}
