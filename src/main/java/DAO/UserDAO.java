package DAO;

import entities.User;
import jakarta.persistence.EntityManager;

public class UserDAO extends BaseDAO<User> {
    public UserDAO(EntityManager entityManager) {
        super(User.class, entityManager);
    }
}

