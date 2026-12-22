package br.com.clueit.nfse.persistence.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Destinatários do e-mail da NFe (tabela {@code nfe_email}) — espelho do
 * {@code XXLCP_NFE_EMAILS} do legado, incluindo a semântica do {@code SENT_FLAG}
 * (N pendente, Y enviado, E erro). O endereço vem da integração do cliente, não
 * do XML: no legado o {@code Customers.E19_EMAIL} nunca é usado no envio.
 */
@Entity
@Table(name = "nfe_email")
public class NfeEmailEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "emissao_id")
    public Long emissaoId;

    @Column(name = "para")
    public String para;

    @Column(name = "copia")
    public String copia;

    @Column(name = "copia_oculta")
    public String copiaOculta;

    @Column(name = "descricao")
    public String descricao;

    @Column(name = "enviado")
    public String enviado;

    @Column(name = "erro")
    public String erro;

    @Column(name = "enviado_em")
    public LocalDateTime enviadoEm;

    @Column(name = "criado_em", insertable = false, updatable = false)
    public LocalDateTime criadoEm;

    /** Pendentes de uma emissão (flag N, como o legado). */
    public static List<NfeEmailEntity> pendentes(Long emissaoId) {
        return list("emissaoId = ?1 and enviado = 'N'", emissaoId);
    }
}
