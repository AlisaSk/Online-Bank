package entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;

import java.util.Date;

@Entity
@Table(name = "operate")
@IdClass(OperateId.class)
public class Operate {

    @Id
    @Column(name = "id_card")
    private Integer idCard;

    @Id
    @Column(name = "id_atm")
    private Integer idAtm;

    @Id
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "date", nullable = false)
    @NotNull
    @PastOrPresent(message = "Date must be in the past or present")
    private Date date;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_card", insertable = false, updatable = false)
    private Card card;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_atm", insertable = false, updatable = false)
    private ATM atm;

    @Column(name = "operation_type", nullable = false, length = 30)
    @NotNull
    @Pattern(regexp = "deposit|withdraw", message = "Operation type must be 'deposit' or 'withdraw'")
    private String operationType;

    // Getters and setters

    public Integer getIdCard() {
        return idCard;
    }

    public void setIdCard(Integer idCard) {
        this.idCard = idCard;
    }

    public Integer getIdAtm() {
        return idAtm;
    }

    public void setIdAtm(Integer idAtm) {
        this.idAtm = idAtm;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Card getCard() {
        return card;
    }

    public void setCard(Card card) {
        this.card = card;
    }

    public ATM getAtm() {
        return atm;
    }

    public void setAtm(ATM atm) {
        this.atm = atm;
    }

    public String getOperationType() {
        return operationType;
    }

    public void setOperationType(String operationType) {
        this.operationType = operationType;
    }
}
