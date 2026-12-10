/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.persistence;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.criteria.CriteriaQuery;

/**
 * Fecha: 09 / 12 / 2026
 * @author Juan José Lozano Holguín
 * Objetivo: 
 */
public abstract class AbstractFacade<T> {

    private Class<T> entityClass;

    public AbstractFacade(Class<T> entityClass) {
        this.entityClass = entityClass;
    }    

    public void create(T entity) {
        executeTransaction(em -> {
            em.persist(entity);
            return null;
        });
    }

    public T edit(T entity) {
        return executeTransaction(em -> em.merge(entity));
    }

    public void remove(T entity) {
        executeTransaction(em -> {
            T managed = em.merge(entity);
            em.remove(managed);
            return null;
        });
    }

    public T find(Object id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(entityClass, id);
        } finally {
            em.close();
        }
    }

    public List<T> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            CriteriaQuery<T> cq = em.getCriteriaBuilder().createQuery(entityClass);
            cq.select(cq.from(entityClass));
            return em.createQuery(cq).getResultList();
        } finally {
            em.close();
        }
    }

    public List<T> findRange(int[] range) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            CriteriaQuery<T> cq = em.getCriteriaBuilder().createQuery(entityClass);
            cq.select(cq.from(entityClass));
            return em.createQuery(cq)
                    .setMaxResults(range[1] - range[0])
                    .setFirstResult(range[0])
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public int count() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            CriteriaQuery<Long> cq = em.getCriteriaBuilder().createQuery(Long.class);
            cq.select(em.getCriteriaBuilder().count(cq.from(entityClass)));
            return em.createQuery(cq).getSingleResult().intValue();
        } finally {
            em.close();
        }
    }
    
    private <R> R executeTransaction(java.util.function.Function<EntityManager, R> operation) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            R result = operation.apply(em);
            tx.commit();
            return result;
        } catch (RuntimeException e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }
    
    
    
}