package com.plaintbox;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDateTime;
import jakarta.persistence.PrePersist;

@Entity
public class Reclamacao{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String descricao;
    private String local;
    private LocalDateTime dataCriacao;
    private String status = "Pendente";

    public Reclamacao(){

    }
    public Reclamacao(String titulo, String descricao, String local){
        this.titulo = titulo;
        this.descricao = descricao;
        this.local = local;
        this.dataCriacao = LocalDateTime.now();
    }
    public Long getId(){
        return id;
    }
    public String getTitulo(){
        return titulo;
    }
    public void setTitulo(String titulo){
        this.titulo = titulo;
    }
    public String getDescricao(){
        return descricao;
    }
    public void setDescricao(String descricao){
        this.descricao = descricao;
    }
    public String getLocal(){
        return local;
    }
    public void setLocal(String local){
        this.local = local;
    }
    public LocalDateTime getDataCriacao(){
        return dataCriacao;
    }
    public String getStatus(){
        return status;
    }
    public void setStatus(String status){
        this.status = status;
    }   
    @PrePersist
    protected void antesDeSalvar(){
        if (dataCriacao == null){
        dataCriacao = LocalDateTime.now();
        }
    }
}