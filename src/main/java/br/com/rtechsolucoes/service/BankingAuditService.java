package br.com.rtechsolucoes.service;

import br.com.rtechsolucoes.domain.Audit;
import br.com.rtechsolucoes.repository.BankingAuditRepository;
import io.quarkus.hibernate.reactive.panache.common.WithTransaction;
import io.smallrye.mutiny.Uni;
import io.vertx.core.json.JsonObject;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.reactive.messaging.Incoming;


@ApplicationScoped
public class BankingAuditService {

    private final BankingAuditRepository bankingAuditRepository;

    public BankingAuditService(BankingAuditRepository bankingAuditRepository){
        this.bankingAuditRepository = bankingAuditRepository;
    }

    @Incoming("notificacoes")
    @WithTransaction
    public Uni<Void> consumirMensagem(JsonObject audit){
        Audit auditConvertida =
                new Audit(audit.getString("cnpj"), audit.getString("situacaoCadastral"));
        return bankingAuditRepository.persist(auditConvertida).replaceWithVoid();
    }
}
