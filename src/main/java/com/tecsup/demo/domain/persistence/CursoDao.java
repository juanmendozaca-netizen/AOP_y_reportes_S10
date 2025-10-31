package com.tecsup.demo.domain.persistence;

import org.springframework.data.repository.CrudRepository;
import com.tecsup.demo.domain.entities.Curso;

public interface CursoDao extends CrudRepository<Curso, Integer> {
}
