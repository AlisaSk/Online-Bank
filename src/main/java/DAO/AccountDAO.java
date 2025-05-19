package DAO;

import entities.Account;
import jakarta.persistence.EntityManager;

public class AccountDAO extends BaseDAO<Account> {
    public AccountDAO(EntityManager entityManager) {
        super(Account.class, entityManager);
    }
}
