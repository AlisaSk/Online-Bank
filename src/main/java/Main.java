import entities.BankEmployeeBranch;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import service.AddressService;
import service.CardService;
import service.ReportService;
import service.TransferService;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {

    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("default");

    public static void main(String[] args) {
        System.out.println("Choose action to perform:");
        System.out.println("insert, update, delete, inheritance, manytomany, transaction, bad_transaction");

        System.out.println("-----------------------");
//        Unable action

//        String action = "insert";
//        String action = "delete";
//        String action = "update";
//        String action = "inheritance";
        //String action = "manytomany";
        String action = "transaction";
//        String action = "bad_transaction";


        System.out.println("Action " + action + " in progress...");

        EntityManager em = emf.createEntityManager();

        CardService cardService = new CardService(em);
        TransferService transferService = new TransferService(em);
        AddressService addressService = new AddressService(em);
        ReportService reportService = new ReportService(em);

        switch (action) {
            case "insert":
                boolean addCardSuccess = cardService.insertNewCard("1234567890123456", 1);
                System.out.println(addCardSuccess ? "Card inserted successfully." : "Failed to insert card.");
                break;

            case "update":
                boolean updateSuccess = addressService.updateStreet(1, "New Paris Street");
                System.out.println(updateSuccess ? "Address updated." : "Failed to update address.");
                break;

            case "delete":
                boolean deleteCardSuccess = cardService.deleteCard("1234567890123456");
                System.out.println(deleteCardSuccess ? "Card was deleted successfully." : "Failed to delete card.");
                break;

            case "inheritance":
                reportService.printClientsWithLogin();
                break;

            case "manytomany":
                reportService.printEmployeesAndBranches();
                break;


            case "transaction":
                boolean transferSuccess = transferService.performSecureTransfer(1, 2, new BigDecimal("500.00"));
                System.out.println(transferSuccess ? "Transfer successful." : "Transfer failed.");
                break;

            case "bad_transaction":
                boolean failed = transferService.badTransfer(1, 2, BigDecimal.valueOf(50));
                System.out.println("Transfer successful: " + failed);
                break;

            default:
                System.out.println("Unknown action.");
        }

        System.out.println("-----------------------");

        em.close();
        emf.close();
    }

}
