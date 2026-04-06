package br.com.fiap.cp2.api.cliente;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;


@Table
public record DadosAtualizarCliente(

        @NotNull
        Long id,

        String nome,
        String email,
        String telefone,
        String endereco
) {}