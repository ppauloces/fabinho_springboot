package br.com.smecel.contratos.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Municipio extends EntidadeBase implements Descritivel {

    @NotBlank(message = "Informe o nome do município")
    private String nome;

    @NotBlank(message = "Informe a UF")
    @Pattern(regexp = "[A-Za-z]{2}", message = "A UF deve ter 2 letras")
    @Column(length = 2)
    private String uf;

    @NotBlank(message = "Informe o CNPJ")
    private String cnpj;

    @NotBlank(message = "Informe o nome do responsável")
    private String responsavel;

    private String telefone;

    @Email(message = "E-mail inválido")
    private String email;

    @OneToMany(mappedBy = "municipio")
    private List<Contrato> contratos = new ArrayList<>();

    public Municipio() {
    }

    public Municipio(String nome, String uf, String cnpj, String responsavel, String telefone, String email) {
        this.nome = nome;
        this.uf = uf;
        this.cnpj = cnpj;
        this.responsavel = responsavel;
        this.telefone = telefone;
        this.email = email;
    }

    @Override
    public String getDescricao() {
        return nome + "/" + uf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getUf() {
        return uf;
    }

    public void setUf(String uf) {
        this.uf = uf == null ? null : uf.toUpperCase();
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Contrato> getContratos() {
        return contratos;
    }

    public void setContratos(List<Contrato> contratos) {
        this.contratos = contratos;
    }
}
