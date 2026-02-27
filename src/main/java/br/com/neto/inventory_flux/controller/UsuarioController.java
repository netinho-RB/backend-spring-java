package br.com.neto.inventory_flux.controller;

import br.com.neto.inventory_flux.model.Usuario;
import br.com.neto.inventory_flux.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepository repository;

    @GetMapping
    public List<Usuario> listar() {
        return repository.findAll();
    }

    @GetMapping("/criar-teste")
    public String criarTeste() {
        Usuario u = new Usuario();
        u.setNome("Neto Desenvolvedor");
        u.setEmail("neto@tech.com");
        u.setSenha("senha123");

        repository.save(u);
        return "Usuário criado com sucesso no MySQL!";
    }
}