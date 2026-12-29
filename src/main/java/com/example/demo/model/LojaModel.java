package com.example.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table (name = "loja")
public class LojaModel {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)

private Long id;
@Column(name = "razao_social", nullable = false)
    private String razaoSocial;
        @Column(nullable = false, length = 150)
    private String nomeFantasia;
        @Column(nullable = false)
    private String senha;
        @Column(nullable = false, unique = true, length = 14)
    private String cnpj;
        @Column(nullable = false, length = 150)
    private String email;
    @Column(nullable = false, length = 11)
    private String telefone;
        @Column(length = 150)
    private String responsavel;private String endereco;
    @Column(nullable = false, updatable = false)
    private LocalDateTime dataCadastro;
protected LojaModel() {

}
@PrePersist
protected void onCreate() {
            if (dataCadastro == null) {
            dataCadastro = LocalDateTime.now();
        }
}
public Long getId() {
        return id;
    }
public String getRazaoSocial() {
        return razaoSocial;
    }
public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

public String getNomeFantasia() {
        return nomeFantasia;
    }
    public void setNomeFantasia(String nomeFantasia) {
        this.nomeFantasia = nomeFantasia;
    }
public String getSenha() {
        return senha;
    }
    public void setSenha(String senha) {
        this.senha = senha;
    }
public String getCnpj() {
        return cnpj;
    }
    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
public String getEmail() {
        return email;
    }
public void setEmail(String email) {
        this.email = email;
    }

public String getTelefone() {
        return telefone;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
public String getResponsavel() {
        return responsavel;
    }
    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }
public String getEndereco() {
        return endereco;
    }
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }
    

}