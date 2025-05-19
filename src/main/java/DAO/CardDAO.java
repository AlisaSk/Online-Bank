package DAO;

import entities.*;
import jakarta.persistence.EntityManager;

import java.util.List;

public class CardDAO extends BaseDAO<Card> {

    public CardDAO(EntityManager entityManager) {
        super(Card.class, entityManager); // BaseDao должен принимать EntityManager
    }

    public List<Card> findByCardNumber(String number) {
        return entityManager.createQuery(
                        "SELECT c FROM Card c WHERE c.cardNumber = :number", Card.class)
                .setParameter("number", number)
                .getResultList();
    }

    public List<Card> findByType(String type) {
        return entityManager.createQuery(
                        "SELECT c FROM Card c WHERE c.type = :type", Card.class)
                .setParameter("type", type)
                .getResultList();
    }
}
