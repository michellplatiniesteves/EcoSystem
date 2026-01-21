package EcoSystem.entidade;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.validation.annotation.Validated;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "tb_usuarios")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class Usuario  implements Serializable {

    @Id
    @SequenceGenerator(initialValue = 1,allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(unique = true)
    private String nome;
    @Column(unique = true)
    private String email;
    @Column(unique = true)
    private String senha;
    @Column(unique = true)
    private String cpf;
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "usuarios_roles",
    joinColumns = {@JoinColumn(name = "id_usuario")},
    inverseJoinColumns = {@JoinColumn(name = "id_roles")})
    private Set<Roles> roles;
    @Column(name ="data_criacao" )
    private LocalDateTime dataCriacao;

}
