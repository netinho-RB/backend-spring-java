package br.com.neto.inventory_flux.controller;
import br.com.neto.inventory_flux.model.Usuario;
import br.com.neto.inventory_flux.model.Pedido;
import br.com.neto.inventory_flux.model.Pedido;
import br.com.neto.inventory_flux.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoRepository repository;

    @GetMapping
    public List<Pedido> listar() {
        return repository.findAll();
    }

    @GetMapping("/criar-teste")
    public String criarTeste() {
        Pedido p = new Pedido();
        p.setDataPedido(LocalDateTime.now());
        p.setStatus("PENDENTE");

        // Criamos um objeto usuário apenas com o ID que já existe no seu MySQL
        Usuario dono = new Usuario();
        dono.setId(1);
        p.setUsuario(dono);

        repository.save(p);
        return "Pedido criado com sucesso para o usuário 1!";
    }
}