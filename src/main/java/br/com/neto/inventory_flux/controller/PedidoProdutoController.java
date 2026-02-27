package br.com.neto.inventory_flux.controller;

import br.com.neto.inventory_flux.model.Pedido;
import br.com.neto.inventory_flux.model.PedidoProduto;
import br.com.neto.inventory_flux.model.Produto;
import br.com.neto.inventory_flux.repository.PedidoProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/pedido-itens")
public class PedidoProdutoController {

    @Autowired
    private PedidoProdutoRepository repository;

    @GetMapping
    public List<PedidoProduto> listar() {
        return repository.findAll();
    }

    @GetMapping("/criar-teste")
    public String criarTeste() {
        PedidoProduto item = new PedidoProduto();

        // Associando ao Pedido ID 1 que você já criou com sucesso!
        Pedido ped = new Pedido();
        ped.setId(1);

        // Associando ao Produto ID 1 (seu Teclado Mecânico)
        Produto prod = new Produto();
        prod.setId(1);

        item.setPedido(ped);
        item.setProduto(prod);
        item.setQuantidade(5); // Simulando a venda de 5 unidades

        repository.save(item);
        return "Item adicionado ao carrinho do Pedido 1 com sucesso!";
    }
}