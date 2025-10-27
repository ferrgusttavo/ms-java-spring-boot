package br.com.ferrgusttavo.ms_produtos.model;

import br.com.ferrgusttavo.ms_produtos.dto.ProdutoRequestDto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tb_produtos")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private Integer qtde;

    @Column(nullable = true)
    private String descricao;

    private Float preco;

    public static Produto fromDto(ProdutoRequestDto dto) {
        return new Produto(
                dto.id(),
                dto.nome(),
                dto.qtde(),
                dto.descricao(),
                dto.preco()
        );
    }
}
