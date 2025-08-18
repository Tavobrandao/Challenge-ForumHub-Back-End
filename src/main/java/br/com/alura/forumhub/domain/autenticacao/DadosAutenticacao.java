package br.com.alura.forumhub.domain.autenticacao;

public record DadosAutenticacao(String email, String senha) {
    public record DadosTokenJWT(String token) {
    }
}
