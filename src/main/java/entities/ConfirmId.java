package entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import org.hibernate.Hibernate;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ConfirmId implements Serializable {
    private Integer transactionId;
    private Integer userId;

    public ConfirmId() {}

    public ConfirmId(Integer transactionId, Integer userId) {
        this.transactionId = transactionId;
        this.userId = userId;
    }

    // getters и setters если нужно

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ConfirmId)) return false;
        ConfirmId that = (ConfirmId) o;
        return Objects.equals(transactionId, that.transactionId) &&
                Objects.equals(userId, that.userId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(transactionId, userId);
    }
}