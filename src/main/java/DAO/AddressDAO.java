package DAO;

import entities.Address;
import jakarta.persistence.EntityManager;

public class AddressDAO extends BaseDAO<Address> {

    public AddressDAO(EntityManager entityManager) {
        super(Address.class, entityManager);
    }

    public boolean updateStreet(int userId, String newStreet) {
        Address address = entityManager.find(Address.class, userId);
        if (address == null) {
            return false;
        }
        address.setStreet(newStreet);
        return true;
    }
}

