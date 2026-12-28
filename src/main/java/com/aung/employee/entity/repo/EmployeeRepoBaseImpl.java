package com.aung.employee.entity.repo;

import java.util.List;
import java.util.function.Function;

import org.springframework.data.jpa.repository.support.JpaEntityInformation;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;


import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;

public class EmployeeRepoBaseImpl<T, ID> extends SimpleJpaRepository<T, ID> implements EmployeeRepoBase<T, ID>{

		private final EntityManager entityManager;
		
		public EmployeeRepoBaseImpl(JpaEntityInformation<T, ID> entityInformation, EntityManager entityManager) {
			super(entityInformation, entityManager);
			this.entityManager = entityManager;
		}
		
		@Override
		public <R> List<R> queryAll(Function<CriteriaBuilder, CriteriaQuery<R>> queryFun) {
			var criteriaQuery = queryFun.apply(entityManager.getCriteriaBuilder());
			var query = entityManager.createQuery(criteriaQuery);
			return query.getResultList();
		}
}
