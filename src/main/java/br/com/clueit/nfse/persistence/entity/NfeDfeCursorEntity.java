package br.com.clueit.nfse.persistence.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.List;

/**
 * Cursor da distribuição DFe por CNPJ (tabela {@code nfe_dfe_cursor}).
 * O NSU tem consumidor ÚNICO: ativar aqui exige desligar o job de consulta
 * NSU do legado para o mesmo CNPJ (cutover atômico — plano, onda 3).
 */
@Entity
@Table(name = "nfe_dfe_cursor")
public class NfeDfeCursorEntity extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "cnpj")
    public String cnpj;

    @Column(name = "uf")
    public String uf;

    /** NFE ou CTE — a SEFAZ mantém sequências NSU separadas, em serviços distintos. */
    @Column(name = "modelo")
    public String modelo;

    @Column(name = "ult_nsu")
    public String ultNsu;

    @Column(name = "max_nsu")
    public String maxNsu;

    @Column(name = "ativo")
    public Boolean ativo;

    public static List<NfeDfeCursorEntity> ativos() {
        return list("ativo", true);
    }

    public static NfeDfeCursorEntity porCnpjModelo(String cnpj, String modelo) {
        return find("cnpj = ?1 and modelo = ?2", cnpj, modelo).firstResult();
    }
}
