
package com.senai.jonatas.funcionarios.mapper;
import com.senai.jonatas.funcionarios.dto.FuncionarioRequest;
import com.senai.jonatas.funcionarios.dto.FuncionarioResponse;
import com.senai.jonatas.funcionarios.entity.Funcionario;
public final class FuncionarioMapper {
  private FuncionarioMapper(){}
  public static Funcionario toEntity(FuncionarioRequest req){
    return Funcionario.builder().nome(req.nome()).email(req.email()).cargo(req.cargo()).salario(req.salario()).dataAdmissao(req.dataAdmissao()).build();
  }
  public static void updateEntity(Funcionario e, FuncionarioRequest req){
    e.setNome(req.nome()); e.setEmail(req.email()); e.setCargo(req.cargo()); e.setSalario(req.salario()); e.setDataAdmissao(req.dataAdmissao());
  }
  public static FuncionarioResponse toResponse(Funcionario e){
    return new FuncionarioResponse(e.getId(), e.getNome(), e.getEmail(), e.getCargo(), e.getSalario(), e.getDataAdmissao(), e.getAtivo());
  }
  public static com.senai.jonatas.funcionarios.dto.FuncionarioWithDepartamentoResponse toResponseWithDepartamento(Funcionario e){
    var d = e.getDepartamento();
    Long depId = d==null?null:d.getId(); String depNome = d==null?null:d.getNome(); String depSigla = d==null?null:d.getSigla(); Boolean depAtivo = d==null?null:d.getAtivo();
    return new com.senai.jonatas.funcionarios.dto.FuncionarioWithDepartamentoResponse(e.getId(),e.getNome(),e.getEmail(),e.getCargo(),e.getSalario(),e.getDataAdmissao(),e.getAtivo(),depId,depNome,depSigla,depAtivo);
  }
}
