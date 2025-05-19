package entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import org.hibernate.Hibernate;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class CloseId implements Serializable {
    private Integer userId;
    private Integer accountId;

    public CloseId() {}

    public CloseId(Integer userId, Integer accountId) {
        this.userId = userId;
        this.accountId = accountId;
    }

    // getters и setters если нужно

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CloseId)) return false;
        CloseId that = (CloseId) o;
        return Objects.equals(userId, that.userId) &&
                Objects.equals(accountId, that.accountId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, accountId);
    }
}