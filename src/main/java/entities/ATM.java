package entities;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "ATM")
public class ATM {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "atm_id", unique = true, nullable = false)
    private Integer atmId;

    @Column(unique = true, nullable = false, length = 30)
    private String location;

    @OneToMany(mappedBy = "atm")
    private List<Operate> operates;

    public Integer getAtmId() {
        return atmId;
    }

    public void setAtmId(Integer atmId) {
        this.atmId = atmId;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public List<Operate> getOperates() {
        return operates;
    }

    public void setOperates(List<Operate> operates) {
        this.operates = operates;
    }

}