package entities;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "bank_branch")
public class BankBranch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "branch_id", unique = true, nullable = false)
    private Integer branchId;

    @Column(name = "location", nullable = false, unique = true, length = 50)
    private String location;

    @OneToMany(mappedBy = "branch")
    private List<BankEmployeeBranch> employeeBranches;

    public Integer getBranchId() {
        return branchId;
    }

    public void setBranchId(Integer branchId) {
        this.branchId = branchId;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public List<BankEmployeeBranch> getEmployeeBranches() {
        return employeeBranches;
    }

    public void setEmployeeBranches(List<BankEmployeeBranch> employeeBranches) {
        this.employeeBranches = employeeBranches;
    }
}
