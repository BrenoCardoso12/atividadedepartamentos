
package com.senai.jonatas.funcionarios.service;
import com.senai.jonatas.funcionarios.dto.*; import com.senai.jonatas.funcionarios.entity.Departamento; import com.senai.jonatas.funcionarios.exceptions.*; import com.senai.jonatas.funcionarios.repository.DepartamentoRepository;
import jakarta.transaction.Transactional; import org.springframework.stereotype.Service; import java.util.List;
@Service
public class DepartamentoService {
  private final DepartamentoRepository repository;
  public DepartamentoService(DepartamentoRepository repository){ this.repository = repository; }
  private DepartamentoResponse toResponse(Departamento d){ long total = d.getFuncionarios()==null?0:d.getFuncionarios().size(); return new DepartamentoResponse(d.getId(), d.getNome(), d.getSigla(), d.getAtivo(), total); }
  public List<DepartamentoResponse> listar(){ return repository.findAllByOrderByNomeAsc().stream().map(this::toResponse).toList(); }
  public List<DepartamentoResponse> listarAtivos(){ return repository.findByAtivoTrueOrderByNomeAsc().stream().map(this::toResponse).toList(); }
  @Transactional public DepartamentoResponse criar(DepartamentoRequest req){
    if(repository.existsByNomeIgnoreCase(req.nome())) throw new BusinessException("Já existe departamento com o nome informado");
    var d = Departamento.builder().nome(req.nome().trim()).sigla(req.sigla().trim().toUpperCase()).ativo(req.ativo()==null?Boolean.TRUE:req.ativo()).build();
    d = repository.save(d); return toResponse(d);
  }
  @Transactional public DepartamentoResponse atualizar(Long id, DepartamentoRequest req){
    var d = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Departamento não encontrado"));
    if(!d.getNome().equalsIgnoreCase(req.nome()) && repository.existsByNomeIgnoreCase(req.nome())) throw new BusinessException("Já existe departamento com o nome informado");
    d.setNome(req.nome().trim()); d.setSigla(req.sigla().trim().toUpperCase()); if(req.ativo()!=null) d.setAtivo(req.ativo()); return toResponse(d);
  }
  @Transactional public DepartamentoResponse inativar(Long id){
    var d = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Departamento não encontrado"));
    d.setAtivo(false); return toResponse(d);
  }
  public Departamento buscarAtivoPorId(Long id){
    return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Departamento não encontrado"));
  }
}
