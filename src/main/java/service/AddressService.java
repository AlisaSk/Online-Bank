package service;

import DAO.AddressDAO;
import entities.Address;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class AddressService {

    private final AddressDAO addressDAO;
    private final EntityManager em;

    public AddressService(EntityManager em) {
        this.em = em;
        this.addressDAO = new AddressDAO(em);
    }

    public boolean updateStreet(int userId, String newStreet) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Address address = addressDAO.findById(userId);
            if (address == null) {
                System.out.println("Address not found");
                tx.rollback();
                return false;
            }

            address.setStreet(newStreet);
            tx.commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            if (tx.isActive()) tx.rollback();
            return false;
        }
    }
}
