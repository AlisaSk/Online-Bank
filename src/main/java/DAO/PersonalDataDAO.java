package DAO;

import entities.PersonalData;
import jakarta.persistence.EntityManager;

public class PersonalDataDAO extends BaseDAO<PersonalData> {
    public PersonalDataDAO(EntityManager entityManager) {
        super(PersonalData.class, entityManager);
    }
}

