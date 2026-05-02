package br.com.rtechsolucoes.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

@Entity
@Schema(name = "Audit", description = "Entidade de auditoria bancária")
public class Audit {

    public Audit() {

    }

    public Audit(String cnpj, String status) {
        this.cnpj = cnpj;
        this.status = status;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único da auditoria", example = "1")
    private Long id;

    @Schema(description = "CNPJ da empresa auditada", example = "12345678901234", required = true)
    private String cnpj;

    @Schema(description = "Situação cadastral da empresa", example = "ATIVO", required = true)
    private String status;

    public Long getId() {
        return id;
    }

    public String getCnpj() {
        return cnpj;
    }

    public String getStatus() {
        return status;
    }
}
