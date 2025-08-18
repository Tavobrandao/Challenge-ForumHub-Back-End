package br.com.alura.forumhub.controller;

import br.com.alura.forumhub.domain.curso.Curso;
import br.com.alura.forumhub.domain.topico.*;
import br.com.alura.forumhub.domain.usuario.Usuario;
import jakarta.persistence.EntityManager;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page; // Importe a classe Page
import org.springframework.data.domain.Pageable; // Importe a classe Pageable
import org.springframework.data.web.PageableDefault; // Importe a anotação
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*; // Importe GetMapping
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository repository;

    @Autowired
    private EntityManager entityManager;

    @PostMapping
    @Transactional
    public ResponseEntity cadastrar(@RequestBody @Valid DadosCadastroTopico dados, UriComponentsBuilder uriBuilder) {
        var autor = entityManager.getReference(Usuario.class, dados.idAutor());
        var curso = entityManager.getReference(Curso.class, dados.idCurso());
        var topico = new Topico(dados, autor, curso);
        repository.save(topico);

        var uri = uriBuilder.path("/topicos/{id}").buildAndExpand(topico.getId()).toUri();
        // Para a resposta do cadastro, também seria ideal usar um DTO, faremos isso mais tarde.
        return ResponseEntity.created(uri).body(topico);
    }

    @GetMapping
    public ResponseEntity<Page<DadosListagemTopico>> listar(@PageableDefault(size = 10, sort = {"dataCriacao"}) Pageable paginacao) {
        // O método findAll agora recebe o objeto de paginação
        // O .map() converte cada Topico da página para um DadosListagemTopico
        var page = repository.findAll(paginacao).map(DadosListagemTopico::new);

        return ResponseEntity.ok(page);
    }

    @GetMapping("/{id}")
    public ResponseEntity detalhar(@PathVariable Long id) {
        // Busca o tópico no banco de dados pelo id.
        // O método getReferenceById é otimizado, ele cria uma referência ao objeto
        // sem necessariamente ir ao banco de dados imediatamente.
        var topico = repository.getReferenceById(id);

        // Retorna 200 OK com o DTO de detalhamento no corpo.
        return ResponseEntity.ok(new DadosDetalhamentoTopico(topico));
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity atualizar(@PathVariable Long id, @RequestBody @Valid DadosAtualizacaoTopico dados) {
        var topico = repository.getReferenceById(id);
        topico.atualizarInformacoes(dados);

        // A boa prática é devolver o recurso atualizado.
        return ResponseEntity.ok(new DadosDetalhamentoTopico(topico));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity excluir(@PathVariable Long id) {
        // Verifica se o tópico existe antes de tentar deletar
        if (!repository.existsById(id)) {
            // Se não existir, você pode retornar um 404 Not Found
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);

        // De acordo com as boas práticas do REST, uma requisição DELETE bem-sucedida
        // deve retornar o status 204 No Content, indicando que a operação foi
        // realizada, mas não há conteúdo para retornar no corpo da resposta.
        return ResponseEntity.noContent().build();
    }
}