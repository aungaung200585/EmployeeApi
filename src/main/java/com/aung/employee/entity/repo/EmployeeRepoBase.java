package com.aung.employee.entity.repo;

import java.util.List;
import java.util.function.Function;

import org.springframework.data.jpa.repository.support.JpaRepositoryImplementation;
import org.springframework.data.repository.NoRepositoryBean;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;

@NoRepositoryBean
public interface EmployeeRepoBase<T, ID> extends JpaRepositoryImplementation<T, ID> {
    <R> List<R> queryAll(Function<CriteriaBuilder, CriteriaQuery<R>> queryFun);
}