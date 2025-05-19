package entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import org.hibernate.Hibernate;

import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

@Embeddable
public class OperateId implements Serializable {
    private Integer idCard;
    private Integer idAtm;
    private java.time.LocalDateTime date;

    public OperateId() {}

    public OperateId(Integer idCard, Integer idAtm, java.time.LocalDateTime date) {
        this.idCard = idCard;
        this.idAtm = idAtm;
        this.date = date;
    }

    // getters и setters если нужно

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof OperateId)) return false;
        OperateId that = (OperateId) o;
        return Objects.equals(idCard, that.idCard) &&
                Objects.equals(idAtm, that.idAtm) &&
                Objects.equals(date, that.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idCard, idAtm, date);
    }
}