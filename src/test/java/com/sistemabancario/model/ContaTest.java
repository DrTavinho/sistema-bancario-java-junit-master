package com.sistemabancario.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContaTest {
    
    @Test
    void testAddMovimentacao() {
        //TODO: Você precisa implementar este teste
    }

    @Test
    void testR01FormatoInvalido() {
        final Conta instance = new Conta();
        assertThrows(IllegalArgumentException.class, () -> instance.setNumero("1236-32"));
    }

    @Test
    void testR02PoupancaFalsa() {
        final Conta instance = new Conta();
        assertThrows(IllegalArgumentException.class, () -> instance.setPoupanca(false));
    }

    @Test
    void testR03ContaEspecial() {
        final Conta instance = new Conta();
        assertThrows(IllegalArgumentException.class, () -> instance.setLimite(199));
    }

    @Test
    void testR04NULLMovimentacao() {
        final Conta instance = new Conta();
        assertThrows(NullPointerException.class, () -> instance.setLimite(null));
    }

    @Test
    void testR05NewMovimentacao() {
        final Conta instance = new Conta();
        assertThrows(IllegalArgumentException.class, () -> instance.setNumero("4124-12"));
    }
}
