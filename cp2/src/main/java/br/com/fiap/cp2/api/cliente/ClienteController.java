package br.com.fiap.cp2.api.cliente;

import br.com.fiap.cp2.api.cliente.*;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteRepository repository;

    // GET - listar
    @GetMapping
    public List<DadosListagemCliente> listar() {
        return repository.findAllByAtivoTrue()
                .stream()
                .map(c -> new DadosListagemCliente(c.getId(), c.getNome(), c.getEmail()))
                .toList();
    }

    // GET por ID
    @GetMapping("/{id}")
    public DadosDetalhamentoCliente detalhar(@PathVariable Long id) {
        var c = repository.getReferenceById(id);
        return new DadosDetalhamentoCliente(
                c.getId(), c.getNome(), c.getEmail(),
                c.getCpf(), c.getTelefone(),
                c.getEndereco(), c.getAtivo()
        );
    }

    // POST
    @PostMapping
    @Transactional
    public void cadastrar(@RequestBody @Valid DadosCadastroCliente dados) {
        repository.save(new Cliente(dados));
    }

    // PUT
    @PutMapping
    @Transactional
    public void atualizar(@RequestBody @Valid DadosAtualizarCliente dados) {
        var cliente = repository.getReferenceById(dados.id());
        cliente.atualizar(dados);
    }

    // DELETE lógico
    @DeleteMapping("/{id}")
    @Transactional
    public void excluir(@PathVariable Long id) {
        var cliente = repository.getReferenceById(id);
        cliente.excluir();
    }
}