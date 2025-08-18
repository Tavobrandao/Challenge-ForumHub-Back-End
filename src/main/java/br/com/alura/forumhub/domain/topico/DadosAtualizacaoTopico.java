package br.com.alura.forumhub.domain.topico;

import jakarta.validation.constraints.NotNull;

// Para atualização, os campos são opcionais.
// O cliente pode querer atualizar só o título, só a mensagem, ou ambos.
// A validação @NotNull no id é para garantir que o path variable foi recebido.
// Os demais campos não precisam de validação @NotBlank aqui,
// pois a lógica de atualização tratará os valores nulos.
public record DadosAtualizacaoTopico(
        String titulo,
        String mensagem,
        StatusTopico status
) {
}