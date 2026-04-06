package br.com.fiap.cp2.api.cliente;

public record DadosDetalhamentoCliente(
        Long id,
        String nome,
        String email,
        String cpf,
        String telefone,
        String endereco,
        Boolean ativo
) {}