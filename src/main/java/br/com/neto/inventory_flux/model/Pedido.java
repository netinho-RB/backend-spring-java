package br.com.neto.inventory_flux.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "pedido")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // ESTA LINHA RESOLVE O ERRO:
    @Column(name = "data")
    private LocalDateTime dataPedido;

    private String status;

    public Pedido() {}
    // Adicione isso dentro da sua classe Pedido
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    // E não esqueça do Getter e Setter manual para o Usuario
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    // Getters e Setters (Mantenha como estão)
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public LocalDateTime getDataPedido() { return dataPedido; }
    public void setDataPedido(LocalDateTime dataPedido) { this.dataPedido = dataPedido; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}