package br.com.oficinabike.entity;

import br.com.oficinabike.entity.enums.TipoCubo;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "bicicleta")
public class Bicicleta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 60)
    private String marca;

    @Column(nullable = false, length = 80)
    private String modelo;

    @Column(length = 30)
    private String cor;

    @Column(nullable = false, length = 10)
    private String aro;

    @Column(name = "tamanho_quadro", nullable = false, length = 10)
    private String tamanhoQuadro;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_cubo", nullable = false, length = 10)
    private TipoCubo tipoCubo;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    public Long getId() {
        return id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getAro() {
        return aro;
    }

    public void setAro(String aro) {
        this.aro = aro;
    }

    public String getTamanhoQuadro() {
        return tamanhoQuadro;
    }

    public void setTamanhoQuadro(String tamanhoQuadro) {
        this.tamanhoQuadro = tamanhoQuadro;
    }

    public TipoCubo getTipoCubo() {
        return tipoCubo;
    }

    public void setTipoCubo(TipoCubo tipoCubo) {
        this.tipoCubo = tipoCubo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}
