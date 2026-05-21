package com.sistemabancario.model;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class ClienteTest {
    
    @Test
    void testR01ASetNumeroNull() {
        final Cliente instance = new Cliente();
        assertThrows(NullPointerException.class, () -> instance.setCpf(null));
    }

    @Test
    void testR01BSetDigitosIguais() {
        final Cliente instance = new Cliente();
        assertThrows(IllegalArgumentException.class, () -> instance.setCpf("999999999"));
    }

    @Test
    void testR01CSetEntradaHifen() {
        final Cliente instance = new Cliente();
        assertThrows(IllegalArgumentException.class, () -> instance.setCpf("9954343659-99"));
    }

    @Test
    void testR02SetCPFInvalido() {
        final Cliente instance = new Cliente();
        assertThrows(IllegalArgumentException.class, () -> instance.setCpf("529982247-25"));
    }
    
    @Test
    void testR03CSetNomeNulo() {
        final Cliente instance = new Cliente();
        assertThrows(NullPointerException.class, () -> instance.setNome(null));
    }

    @Test
    void testR04CNomeComSobrenome() {
        final Cliente instance = new Cliente();
        assertThrows(IllegalArgumentException.class, () -> instance.setNome("Antônio"));
    }
    
}
