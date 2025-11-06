package com.diamond.diamondapi.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "gemstones")
public class Gemstone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome é obrigatório")
    @Size(max = 120, message = "Nome deve ter no máximo 120 caracteres")
    private String nome;

    @NotBlank(message = "A cor é obrigatória")
    @Size(max = 20)
    private String cor; // Ex.: D, E, F...

    @NotBlank(message = "A pureza é obrigatória")
    @Size(max = 20)
    private String pureza; // Ex.: IF, VVS1, VVS2, VS1, VS2...

    @NotBlank(message = "O corte é obrigatório")
    @Size(max = 40)
    private String corte; // Ex.: Excellent, Very Good, Good...

    @Positive(message = "Quilate deve ser positivo")
    @Digits(integer = 3, fraction = 2, message = "Quilate com no máximo 3 dígitos e 2 casas decimais")
    private BigDecimal quilate;

    @Positive(message = "Preço deve ser positivo")
    @Digits(integer = 10, fraction = 2, message = "Preço com no máximo 10 dígitos e 2 casas decimais")
    private BigDecimal preco;

    @Size(max = 80)
    private String certificacao; // Número/órgão certificador

    private boolean disponivel = true;

    private LocalDateTime criadoEm = LocalDateTime.now();

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCor() { return cor; }
    public void setCor(String cor) { this.cor = cor; }

    public String getPureza() { return pureza; }
    public void setPureza(String pureza) { this.pureza = pureza; }

    public String getCorte() { return corte; }
    public void setCorte(String corte) { this.corte = corte; }

    public BigDecimal getQuilate() { return quilate; }
    public void setQuilate(BigDecimal quilate) { this.quilate = quilate; }

    public BigDecimal getPreco() { return preco; }
    public void setPreco(BigDecimal preco) { this.preco = preco; }

    public String getCertificacao() { return certificacao; }
    public void setCertificacao(String certificacao) { this.certificacao = certificacao; }

    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }

    public LocalDateTime getCriadoEm() { return criadoEm; }
    public void setCriadoEm(LocalDateTime criadoEm) { this.criadoEm = criadoEm; }
}
