
package com.senai.jonatas.funcionarios.repository;
import com.senai.jonatas.funcionarios.entity.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface FuncionarioRepository extends JpaRepository<Funcionario, Long>{
  List<Funcionario> findAllByOrderByNomeAsc();
  boolean existsByEmailIgnoreCase(String email);
}
