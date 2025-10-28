
package com.senai.jonatas.funcionarios.service;
import com.senai.jonatas.funcionarios.dto.*; import com.senai.jonatas.funcionarios.entity.*; import com.senai.jonatas.funcionarios.exceptions.*; import com.senai.jonatas.funcionarios.mapper.FuncionarioMapper; import com.senai.jonatas.funcionarios.repository.*;
import jakarta.transaction.Transactional; import org.springframework.stereotype.Service; import java.time.LocalDate; import java.util.List;
@Service
public class FuncionarioService {
  private final FuncionarioRepository repository; private final DepartamentoRepository departamentoRepository;
  public FuncionarioService(FuncionarioRepository repository, DepartamentoRepository departamentoRepository){ this.repository=repository; this.departamentoRepository=departamentoRepository; }
  public List<FuncionarioResponse> listar(){ return repository.findAllByOrderByNomeAsc().stream().map(FuncionarioMapper::toResponse).toList(); }
  @Transactional public Result<FuncionarioResponse> criar(FuncionarioRequest req){
    validarEntrada(req); var dep = buscarDepartamentoObrigatorio(req.departamentoId());
    var entity = FuncionarioMapper.toEntity(req); entity.setDepartamento(dep); if(entity.getAtivo()==null) entity.setAtivo(Boolean.TRUE); entity = repository.save(entity);
    return Result.created(FuncionarioMapper.toResponse(entity));
  }
  @Transactional public FuncionarioResponse atualizar(Long id, FuncionarioRequest req){
    validarEntrada(req); var entity = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Funcionário não encontrado"));
    if(req.departamentoId()!=null){ var dep = buscarDepartamentoObrigatorio(req.departamentoId()); entity.setDepartamento(dep); }
    FuncionarioMapper.updateEntity(entity, req); entity = repository.save(entity); return FuncionarioMapper.toResponse(entity);
  }
  @Transactional public FuncionarioResponse inativar(Long id){
    var entity = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Funcionário não encontrado"));
    entity.setAtivo(Boolean.FALSE); entity = repository.save(entity); return FuncionarioMapper.toResponse(entity);
  }
  private void validarEntrada(FuncionarioRequest req){
    if(req.nome()==null || req.nome().trim().length()<3) throw new BusinessException("Nome é obrigatório e deve ter no mínimo 3 caracteres");
    if(req.email()==null || req.email().trim().isEmpty()) throw new BusinessException("E-mail é obrigatório");
    if(req.cargo()==null || req.cargo().trim().isEmpty()) throw new BusinessException("Cargo é obrigatório");
    if(req.salario()==null || req.salario().signum()<=0) throw new BusinessException("Salário deve ser maior que zero");
    if(req.dataAdmissao()==null) throw new BusinessException("Data de admissão é obrigatória");
    if(req.dataAdmissao().isAfter(LocalDate.now())) throw new BusinessException("Data de admissão não pode ser futura");
    if(req.departamentoId()==null) throw new BusinessException("Departamento é obrigatório");
  }
  private Departamento buscarDepartamentoObrigatorio(Long departamentoId){
    var dep = departamentoRepository.findById(departamentoId).orElseThrow(() -> new ResourceNotFoundException("Departamento não encontrado"));
    if(Boolean.FALSE.equals(dep.getAtivo())) throw new BusinessException("Departamento inativo não aceita novos funcionários");
    return dep;
  }
  public record Result<T>(T body, boolean created, boolean reactivated){ public static <T> Result<T> created(T body){ return new Result<>(body,true,false);} public static <T> Result<T> reactivated(T body){ return new Result<>(body,false,true);} }
}
