package com.turmaAluno.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.turmaAluno.entity.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno,Long>{

}