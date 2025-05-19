package entities;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "address")
public class Address {

    @Id
    private Integer userId;

    @Column(name = "municipality", nullable = false, length = 50)
    private String municipality;

    @Column(name = "street", nullable = false, length = 60)
    private String street;

    @Column(name = "postcode", nullable = false, length = 10)
    private String postcode;

    @OneToOne
    @MapsId
    @JoinColumn(name = "user_id")
    @OnDelete(action = OnDeleteAction.CASCADE) // каскадное удаление в базе
    private PersonalData personalData;

    // getters and setters
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public String getMunicipality() { return municipality; }
    public void setMunicipality(String municipality) { this.municipality = municipality; }

    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }

    public String getPostcode() { return postcode; }
    public void setPostcode(String postcode) { this.postcode = postcode; }

    public PersonalData getPersonalData() { return personalData; }
    public void setPersonalData(PersonalData personalData) { this.personalData = personalData; }
}
