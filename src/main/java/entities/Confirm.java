package entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.util.Objects;

@Entity
@Table(name = "confirm")
@IdClass(ConfirmId.class)
public class Confirm {

    @Id
    @NotNull
    @Column(name = "transaction_id")
    private Integer transactionId;

    @Id
    @NotNull
    @Column(name = "user_id")
    private Integer userId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "transaction_id", insertable = false, updatable = false)
    private Transaction transaction;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", insertable = false, updatable = false)
    private BankEmployee bankEmployee;

    public Confirm() {
    }

    public Confirm(Integer transactionId, Integer userId) {
        this.transactionId = transactionId;
        this.userId = userId;
    }

    public Integer getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(Integer transactionId) {
        this.transactionId = transactionId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Transaction getTransaction() {
        return transaction;
    }

    public void setTransaction(Transaction transaction) {
        this.transaction = transaction;
    }

    public BankEmployee getBankEmployee() {
        return bankEmployee;
    }

    public void setBankEmployee(BankEmployee bankEmployee) {
        this.bankEmployee = bankEmployee;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Confirm)) return false;
        Confirm confirm = (Confirm) o;
        return Objects.equals(transactionId, confirm.transactionId) &&
                Objects.equals(userId, confirm.userId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(transactionId, userId);
    }

    @Override
    public String toString() {
        return "Confirm{" +
                "transactionId=" + transactionId +
                ", userId=" + userId +
                '}';
    }
}
