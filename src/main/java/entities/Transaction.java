package entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "transaction",
        uniqueConstraints = @UniqueConstraint(columnNames = {"from_account_id", "transaction_date"}))
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "transaction_id")
    private Integer transactionId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "from_account_id", nullable = false)
    private Account fromAccount;

    @ManyToOne(optional = false)
    @JoinColumn(name = "to_account_id", nullable = false)
    private Account toAccount;

    @NotNull
    @PastOrPresent(message = "Transaction date must be in the past or present")
    @Column(name = "transaction_date", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date transactionDate;

    @NotNull
    @Pattern(regexp = "processing|approved|denied",
            message = "Transaction status must be 'processing', 'approved' or 'denied'")
    @Column(name = "transaction_status", nullable = false, length = 30)
    private String transactionStatus;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = true, message = "Amount must be positive or zero")
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @OneToMany(mappedBy = "transaction")
    private List<Confirm> confirms;


    public Integer getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(Integer transactionId) {
        this.transactionId = transactionId;
    }

    public Account getFromAccount() {
        return fromAccount;
    }

    public void setFromAccount(Account fromAccount) {
        this.fromAccount = fromAccount;
    }

    public Account getToAccount() {
        return toAccount;
    }

    public void setToAccount(Account toAccount) {
        this.toAccount = toAccount;
    }

    public Date getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(Date transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getTransactionStatus() {
        return transactionStatus;
    }

    public void setTransactionStatus(String transactionStatus) {
        this.transactionStatus = transactionStatus;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public List<Confirm> getConfirms() {
        return confirms;
    }

    public void setConfirms(List<Confirm> confirms) {
        this.confirms = confirms;
    }
}
