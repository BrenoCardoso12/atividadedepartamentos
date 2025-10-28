
package com.senai.jonatas.funcionarios.repository;
import com.senai.jonatas.funcionarios.entity.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface DepartamentoRepository extends JpaRepository<Departamento, Long>{
  boolean existsByNomeIgnoreCase(String nome);
  List<Departamento> findByAtivoTrueOrderByNomeAsc();
  List<Departamento> findAllByOrderByNomeAsc();
}
