package service;

import DAO.CardDAO;
import entities.Account;
import entities.Card;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CardService {

    private final CardDAO cardDAO;
    private final EntityManager em;

    public CardService(EntityManager em) {
        this.em = em;
        this.cardDAO = new CardDAO(em);
    }

    public boolean insertNewCard(String cardNumber, int accountId) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();

            Account account = em.find(Account.class, accountId);
            if (account == null) {
                System.out.println("Account with ID=" + accountId + " not found.");
                tx.rollback();
                return false;
            }

            Card newCard = new Card();
            newCard.setCardNumber(cardNumber);
            newCard.setExpiryDate(LocalDate.now().plusYears(3));
            newCard.setCvv("123");
            newCard.setType("debit");
            newCard.setOnlinePurchaseLimit(new BigDecimal("5000.00"));
            newCard.setAccount(account);

            cardDAO.insert(newCard);
            tx.commit();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            if (tx.isActive()) tx.rollback();
            return false;
        }
    }

    public boolean deleteCard(String cardNumber) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Card card = cardDAO.findByCardNumber(cardNumber).stream().findFirst().orElse(null);
            if (card == null) {
                System.out.println("Card not found");
                tx.rollback();
                return false;
            }

            em.remove(card);
            tx.commit();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            if (tx.isActive()) tx.rollback();
            return false;
        }
    }
}

