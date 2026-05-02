package br.com.rtechsolucoes.resource;

import br.com.rtechsolucoes.domain.Audit;
import br.com.rtechsolucoes.repository.BankingAuditRepository;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.enums.SchemaType;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponses;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.List;

@Path("/api/audits")
@Tag(name = "Audit API", description = "API para gerenciamento de auditorias bancárias")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuditResource {

    @Inject
    BankingAuditRepository bankingAuditRepository;

    @GET
    @Operation(summary = "Listar todas as auditorias", description = "Retorna uma lista com todos os registros de auditoria")
    @APIResponses(value = {
            @APIResponse(responseCode = "200", description = "Lista de auditorias retornada com sucesso",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Audit.class, type = SchemaType.ARRAY))),
            @APIResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public Uni<List<Audit>> listarAudits() {
        return bankingAuditRepository.listAll();
    }

    @GET
    @Path("/{cnpj}")
    @Operation(summary = "Buscar auditoria por CNPJ", description = "Retorna os registros de auditoria para um CNPJ específico")
    @APIResponses(value = {
            @APIResponse(responseCode = "200", description = "Auditoria encontrada com sucesso",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Audit.class))),
            @APIResponse(responseCode = "404", description = "Auditoria não encontrada"),
            @APIResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public Uni<List<Audit>> buscarPorCnpj(@PathParam("cnpj") String cnpj) {
        return bankingAuditRepository.find("cnpj", cnpj).list();
    }

    @GET
    @Path("/situacao/{situacao}")
    @Operation(summary = "Buscar auditorias por situação cadastral", description = "Retorna os registros de auditoria para uma situação cadastral específica")
    @APIResponses(value = {
            @APIResponse(responseCode = "200", description = "Lista de auditorias retornada com sucesso",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Audit.class, type = SchemaType.ARRAY))),
            @APIResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public Uni<List<Audit>> buscarPorSituacao(@PathParam("situacao") String situacao) {
        return bankingAuditRepository.find("situacaoCadastral", situacao).list();
    }

    @POST
    @Operation(summary = "Criar nova auditoria", description = "Cria um novo registro de auditoria")
    @APIResponses(value = {
            @APIResponse(responseCode = "201", description = "Auditoria criada com sucesso",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Audit.class))),
            @APIResponse(responseCode = "400", description = "Dados inválidos"),
            @APIResponse(responseCode = "500", description = "Erro interno do servidor")
    })
    public Uni<Response> criarAudit(Audit audit) {
        return bankingAuditRepository.persist(audit)
                .replaceWith(Response.status(Response.Status.CREATED).entity(audit).build());
    }
}
