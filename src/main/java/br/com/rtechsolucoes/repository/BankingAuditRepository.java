package br.com.rtechsolucoes.repository;

import br.com.rtechsolucoes.domain.Audit;
import io.quarkus.hibernate.reactive.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class BankingAuditRepository implements PanacheRepository<Audit> {
}
