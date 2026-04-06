package br.com.fiap.cp2.api.cliente;

public record DadosListagemCliente(
        Long id,
        String nome,
        String email
) {}