package service;

import jakarta.persistence.EntityManager;

import java.util.List;

public class ReportService {

    private final EntityManager em;

    public ReportService(EntityManager em) {
        this.em = em;
    }

    public void printClientsWithLogin() {
        List<Object[]> result = em.createQuery("""
            SELECT c.userId, u.login, c.passportNumber
            FROM Client c
            JOIN User u ON c.userId = u.userId
        """, Object[].class).getResultList();

        System.out.println("Clients with login:");
        for (Object[] row : result) {
            System.out.printf("ID (user): %s, Login (user): %s, Passport (client): %s%n", row[0], row[1], row[2]);
        }
    }

    public void printEmployeesAndBranches() {
        List<Object[]> result = em.createQuery("""
            SELECT e.userId, u.login, b.branchId, b.location
            FROM BankEmployeeBranch beb
            JOIN BankEmployee e ON beb.userId = e.userId
            JOIN User u ON e.userId = u.userId
            JOIN BankBranch b ON beb.branchId = b.branchId
        """, Object[].class).getResultList();

        System.out.println("Bank employees and their branches:");
        for (Object[] row : result) {
            System.out.printf("Emp ID: %s, Login: %s, Branch ID: %s, Location: %s%n",
                    row[0], row[1], row[2], row[3]);
        }
    }
}

