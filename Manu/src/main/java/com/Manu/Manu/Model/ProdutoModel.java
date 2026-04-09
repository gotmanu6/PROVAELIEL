package com.Manu.Manu.Model;

import com.Manu.Manu.ProdutoEnum.StatusProduto;
import jakarta.persistence.*;

@Entity
public class ProdutoModel {
@Id
@GeneratedValue(strategy= GenerationType.IDENTITY)
private Long id;
private String nome;
private String descricao;
private int quantidade;
private double preco;
@Enumerated(EnumType.STRING)
private StatusProduto statusProduto;


    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    public String getDescricao() {
        return descricao;

    }
    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public StatusProduto getStatusProduto() {
        return statusProduto;
    }

    public void setStatusProduto(StatusProduto statusProduto) {
        this.statusProduto = statusProduto;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
