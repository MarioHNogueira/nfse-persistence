package br.com.clueit.nfse.persistence.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.util.List;

/**
 * Configuração da captura de NFS-e por (CNPJ tomador × município).
 * No legado isso vivia como linhas em XXLCP_NFE_JOBS_DETAIL/ARGUMENTS (um job
 * Quartz por par) ou na tabela XXLCP_NFSE_NOTA_CARIOCA — aqui é configuração
 * central, consultável e editável por API.
 */
@Entity
@Table(name = "nfse_captura_config")
public class NfseCapturaConfigEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "cnpj_tomador")
    public String cnpjTomador;

    @Column(name = "municipio")
    public String municipio;

    @Column(name = "padrao")
    public String padrao;

    @Column(name = "url")
    public String url;

    @Column(name = "namespace_ws")
    public String namespaceWs;

    @Column(name = "inscricao_municipal")
    public String inscricaoMunicipal;

    @Column(name = "assina_pedido")
    public Boolean assinaPedido;

    @Column(name = "dias_retroativos")
    public Integer diasRetroativos;

    @Column(name = "ultima_consulta")
    public LocalDate ultimaConsulta;

    @Column(name = "ativo")
    public Boolean ativo;

    public static List<NfseCapturaConfigEntity> ativas() {
        return list("ativo", true);
    }

    public static NfseCapturaConfigEntity porCnpjMunicipio(String cnpj, String municipio) {
        return find("cnpjTomador = ?1 and municipio = ?2", cnpj, municipio).firstResult();
    }
}
