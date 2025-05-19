package DAO;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

public abstract class BaseDAO<T> {
    @PersistenceContext
    protected EntityManager entityManager;

    private final Class<T> entityClass;

    public BaseDAO(Class<T> entityClass, EntityManager em) {
        this.entityClass = entityClass;
        this.entityManager = em;
    }

    public void insert(T entity) {
        entityManager.persist(entity);
    }

    public T findById(Integer id) {
        return entityManager.find(entityClass, id);
    }

    public void update(T entity) {
        entityManager.merge(entity);
    }

    public void delete(T entity) {
        entityManager.remove(entity);
    }

    public List<T> findAll() {
        String jpql = "SELECT e FROM " + entityClass.getSimpleName() + " e";
        return entityManager.createQuery(jpql, entityClass).getResultList();
    }

}