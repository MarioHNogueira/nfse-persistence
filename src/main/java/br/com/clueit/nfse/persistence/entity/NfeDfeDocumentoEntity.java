package br.com.clueit.nfse.persistence.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

/** Documento capturado pela distribuição DFe (tabela {@code nfe_dfe_documento}); XML no S3. */
@Entity
@Table(name = "nfe_dfe_documento")
public class NfeDfeDocumentoEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "cnpj")
    public String cnpj;

    @Column(name = "nsu")
    public String nsu;

    /** NFE ou CTE. */
    @Column(name = "modelo")
    public String modelo;

    @Column(name = "chave_acesso")
    public String chaveAcesso;

    @Column(name = "schema_doc")
    public String schemaDoc;

    @Column(name = "s3_key")
    public String s3Key;

    @Column(name = "estado")
    public String estado;

    @Column(name = "manifestacao_tipo")
    public String manifestacaoTipo;

    @Column(name = "manifestacao_estado")
    public String manifestacaoEstado;

    @Column(name = "manifestacao_msg")
    public String manifestacaoMsg;

    @Column(name = "manifestacao_nprot")
    public String manifestacaoNprot;

    @Column(name = "justificativa")
    public String justificativa;

    @Column(name = "criado_em", insertable = false, updatable = false)
    public LocalDateTime criadoEm;

    public static NfeDfeDocumentoEntity porCnpjNsu(String cnpj, String modelo, String nsu) {
        return find("cnpj = ?1 and modelo = ?2 and nsu = ?3", cnpj, modelo, nsu).firstResult();
    }

    /**
     * Resumos (resNFe) ainda sem manifestação — alvo da ciência automática.
     * Equivale ao filtro do legado (DFeNFeControleDAO.procuraParaManifestoAutomatico):
     * documento incompleto (só resumo) e flag de ciência em (null, N, E).
     */
    public static java.util.List<NfeDfeDocumentoEntity> pendentesDeCiencia(int limite) {
        return find("schemaDoc like 'resNFe%' and chaveAcesso is not null "
                + "and (manifestacaoEstado is null or manifestacaoEstado = 'ERRO')")
                .page(0, limite).list();
    }
}
