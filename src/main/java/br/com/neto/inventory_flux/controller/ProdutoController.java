package br.com.neto.inventory_flux.controller;

import br.com.neto.inventory_flux.model.Produto;
import br.com.neto.inventory_flux.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@CrossOrigin(origins = "*") // Libera o acesso para o seu site
@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoRepository repository;

    @GetMapping
    public List<Produto> listar() {
        return repository.findAll();
    }



    @PostMapping
    public Produto cadastrar(@RequestBody Produto produto) {
        return repository.save(produto);
    }

    @GetMapping("/criar-teste")
    public String criarTeste() {
        Produto p = new Produto();
        p.setNome("Teclado Mecanico Minimalista");
        p.setPreco(new BigDecimal("250.00"));
        p.setQuantidade(10); // Agora com quantidade para não dar erro no site!

        repository.save(p);
        return "Produto criado com sucesso no MySQL!";
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Integer id) {
        repository.deleteById(id);
    }
    // ESSA É A NOVIDADE: Recebe o produto do formulário do site


}