
package com.senai.jonatas.funcionarios.entity;
import jakarta.persistence.*; import jakarta.validation.constraints.*; import lombok.*; import java.math.BigDecimal; import java.time.LocalDate;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@Entity @Table(name="funcionarios", uniqueConstraints=@UniqueConstraint(name="uk_funcionario_email", columnNames="email"))
public class Funcionario {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @NotBlank @Size(min=3) @Column(nullable=false) private String nome;
  @NotBlank @Email @Column(nullable=false, unique=true) private String email;
  @NotBlank @Column(nullable=false) private String cargo;
  @NotNull @DecimalMin("0.01") @Column(nullable=false) private BigDecimal salario;
  @NotNull @Column(nullable=false) private LocalDate dataAdmissao;
  @Column(nullable=false) private Boolean ativo = Boolean.TRUE;
  @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="departamento_id", nullable=false) private Departamento departamento;
}
