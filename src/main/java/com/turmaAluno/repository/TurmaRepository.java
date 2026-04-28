package com.turmaAluno.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.turmaAluno.entity.Turma;

public interface TurmaRepository extends JpaRepository <Turma, Long>{

}