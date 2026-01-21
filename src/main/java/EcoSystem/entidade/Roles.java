package EcoSystem.entidade;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.UUID;

@Entity
@Table(name = "tb_roles")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class Roles implements Serializable {

    @Id
    @SequenceGenerator(initialValue = 1,allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column
    private String role;
}
