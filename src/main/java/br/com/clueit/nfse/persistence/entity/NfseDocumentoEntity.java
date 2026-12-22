package br.com.clueit.nfse.persistence.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

/** NFS-e capturada de uma prefeitura (XML no S3). */
@Entity
@Table(name = "nfse_documento")
public class NfseDocumentoEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "cnpj_tomador")
    public String cnpjTomador;

    @Column(name = "municipio")
    public String municipio;

    /** Hash do XML: ABRASF e DSF não compartilham uma chave natural única. */
    @Column(name = "identificador")
    public String identificador;

    @Column(name = "numero")
    public String numero;

    @Column(name = "cnpj_prestador")
    public String cnpjPrestador;

    @Column(name = "s3_key")
    public String s3Key;

    @Column(name = "estado")
    public String estado;

    @Column(name = "criado_em", insertable = false, updatable = false)
    public LocalDateTime criadoEm;

    public static NfseDocumentoEntity existente(String cnpj, String municipio, String identificador) {
        return find("cnpjTomador = ?1 and municipio = ?2 and identificador = ?3",
                cnpj, municipio, identificador).firstResult();
    }
}
