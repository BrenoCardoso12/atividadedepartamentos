
package com.senai.jonatas.funcionarios.dto;
import jakarta.validation.constraints.*; import java.math.BigDecimal; import java.time.LocalDate;
public record FuncionarioRequest(
  @NotBlank @Size(min=3) String nome,
  @NotBlank @Email String email,
  @NotBlank String cargo,
  @NotNull @DecimalMin("0.01") BigDecimal salario,
  @NotNull LocalDate dataAdmissao,
  @NotNull Long departamentoId
) {}
