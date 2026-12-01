package com.example.lpdm_prova_final

import org.junit.Assert.assertEquals
import org.junit.Test

class MensagemDoContadorTest {

    @Test
    fun listaVazia() {
        assertEquals("Sua lista está vazia", mensagemDoContador(0))
    }

    @Test
    fun listaComUmItem() {
        assertEquals("1 item na lista", mensagemDoContador(1))
    }

    @Test
    fun listaComTresItens() {
        assertEquals("3 itens na lista", mensagemDoContador(3))
    }

    @Test
    fun listaComVariosItens() {
        assertEquals("5 itens na lista", mensagemDoContador(5))
    }
}
