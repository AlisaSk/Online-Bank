package entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import org.hibernate.Hibernate;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class BankEmployeeBranchId implements Serializable {
    private Integer userId;
    private Integer branchId;

    public BankEmployeeBranchId() {}

    public BankEmployeeBranchId(Integer userId, Integer branchId) {
        this.userId = userId;
        this.branchId = branchId;
    }

    // getters и setters если нужно

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BankEmployeeBranchId)) return false;
        BankEmployeeBranchId that = (BankEmployeeBranchId) o;
        return Objects.equals(userId, that.userId) &&
                Objects.equals(branchId, that.branchId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, branchId);
    }
}