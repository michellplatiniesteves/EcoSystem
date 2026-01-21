package EcoSystem.entidade;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "tb_produtos")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode

public class Produto implements Serializable {

    @Id
    @SequenceGenerator(initialValue = 1,allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column
    private String nome;
    @Column
    private String descricao;
    @Column
    private BigDecimal preco;
    @Column(name = "quantidade_estoque")
    private Integer quantidadeEstoque;
    @Column
    private String urlImagem;
    @OneToOne(optional = true,fetch = FetchType.LAZY)
    private Categoria categoria;

}
