package br.com.fiap.cp2.api.cliente;

import jakarta.validation.constraints.*;

public record DadosCadastroCliente(

        @NotBlank
        @Size(min = 3, max = 100)
        String nome,

        @NotBlank
        @Email
        String email,

        @NotBlank
        @Size(min = 11, max = 14)
        String cpf,

        @Size(max = 20)
        String telefone,

        String endereco
) {}