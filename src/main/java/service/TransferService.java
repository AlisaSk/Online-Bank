package service;

import entities.Account;
import entities.Transaction;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.math.BigDecimal;
import java.util.Date;

public class TransferService {

    private final EntityManager em;

    public TransferService(EntityManager em) {
        this.em = em;
    }

    public boolean performSecureTransfer(int fromId, int toId, BigDecimal amount) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.createNativeQuery("SET TRANSACTION ISOLATION LEVEL SERIALIZABLE").executeUpdate();

            Account from = em.find(Account.class, fromId);
            Account to = em.find(Account.class, toId);

            if (from == null || to == null) {
                System.out.println("Accounts not found");
                tx.rollback();
                return false;
            }

            if (from.getBalance().compareTo(amount.floatValue()) < 0) {
                System.out.println("Insufficient funds");
                tx.rollback();
                return false;
            }

            Transaction transaction = new Transaction();
            transaction.setFromAccount(from);
            transaction.setToAccount(to);
            transaction.setTransactionDate(new Date());
            transaction.setTransactionStatus("approved");
            transaction.setAmount(amount);
            em.persist(transaction);

            from.setBalance(from.getBalance() - amount.floatValue());
            to.setBalance(to.getBalance() + amount.floatValue());

            tx.commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            if (tx.isActive()) tx.rollback();
            return false;
        }
    }

    public boolean badTransfer(int fromId, int toId, BigDecimal amount) {
        EntityTransaction tx = em.getTransaction();
        Boolean throw_error = true;
        try {
            tx.begin();
            em.createNativeQuery("SET TRANSACTION ISOLATION LEVEL SERIALIZABLE").executeUpdate();

            Account from = em.find(Account.class, fromId);
            Account to = em.find(Account.class, toId);

            if (from == null || to == null) {
                System.out.println("Accounts not found");
                tx.rollback();
                return false;
            }

            if (from.getBalance().compareTo(amount.floatValue()) < 0) {
                System.out.println("Insufficient funds");
                tx.rollback();
                return false;
            }

            Transaction transaction = new Transaction();
            transaction.setFromAccount(from);
            transaction.setToAccount(to);
            transaction.setTransactionDate(new Date());
            transaction.setTransactionStatus("approved");
            transaction.setAmount(amount);
            em.persist(transaction);

            from.setBalance(from.getBalance() - amount.floatValue());
            // emitate error
            if (throw_error) {
                throw new RuntimeException("Interrupt transaction");
            }
            to.setBalance(to.getBalance() + amount.floatValue());


            tx.commit();
            return true;
        } catch (Exception e) {
            System.out.println("Transaction failed: " + e.getMessage());
            if (tx.isActive()) tx.rollback();
            return false;
        }
    }

}
