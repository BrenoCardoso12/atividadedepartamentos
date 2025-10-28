
package com.senai.jonatas.funcionarios.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@Entity @Table(name="departamentos", uniqueConstraints=@UniqueConstraint(name="uk_departamento_nome", columnNames="nome"))
public class Departamento {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @NotBlank @Size(min=2,max=60) @Column(nullable=false, unique=true, length=60) private String nome;
  @NotBlank @Size(min=2,max=10) @Column(nullable=false, length=10) private String sigla;
  @Column(nullable=false) private Boolean ativo = Boolean.TRUE;
  @OneToMany(mappedBy="departamento", cascade=CascadeType.ALL) @JsonIgnore private List<Funcionario> funcionarios = new ArrayList<>();
}
