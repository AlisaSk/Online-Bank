package DAO;

import entities.Transaction;
import jakarta.persistence.EntityManager;

public class TransactionDAO extends BaseDAO<Transaction> {
    public TransactionDAO(EntityManager entityManager) {
        super(Transaction.class, entityManager);
    }
}

