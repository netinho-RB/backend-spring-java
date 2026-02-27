package br.com.neto.inventory_flux.repository;

import br.com.neto.inventory_flux.model.PedidoProduto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PedidoProdutoRepository extends JpaRepository<PedidoProduto, Integer> {
}