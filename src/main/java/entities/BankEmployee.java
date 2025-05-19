package entities;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "bank_employee")
@PrimaryKeyJoinColumn(name = "user_id")
public class BankEmployee extends User {

    @Column(name = "contract_number", unique = true, nullable = false, length = 20)
    private String contractNumber;

    @Column(name = "position", nullable = false, length = 30)
    private String position;

    public String getContractNumber() {
        return contractNumber;
    }

    public void setContractNumber(String contractNumber) {
        this.contractNumber = contractNumber;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }
}
