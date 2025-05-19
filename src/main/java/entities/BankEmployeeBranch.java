package entities;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import java.io.Serializable;

@Entity
@Table(name = "bank_employee_branch")
@IdClass(BankEmployeeBranchId.class)
public class BankEmployeeBranch implements Serializable {

    @Id
    @Column(name = "user_id")
    private Integer userId;

    @Id
    @Column(name = "branch_id")
    private Integer branchId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", insertable = false, updatable = false, foreignKey = @ForeignKey(name = "fk_bank_employee_branch_employee"))
    @OnDelete(action = OnDeleteAction.CASCADE)
    private BankEmployee bankEmployee;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "branch_id", insertable = false, updatable = false, foreignKey = @ForeignKey(name = "fk_bank_employee_branch_branch"))
    @OnDelete(action = OnDeleteAction.CASCADE)
    private BankBranch branch;

    // Конструкторы
    public BankEmployeeBranch() {}

    public BankEmployeeBranch(Integer userId, Integer branchId) {
        this.userId = userId;
        this.branchId = branchId;
    }

    // Геттеры и сеттеры
    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getBranchId() {
        return branchId;
    }

    public void setBranchId(Integer branchId) {
        this.branchId = branchId;
    }

    public BankEmployee getBankEmployee() {
        return bankEmployee;
    }

    public void setBankEmployee(BankEmployee bankEmployee) {
        this.bankEmployee = bankEmployee;
    }

    public BankBranch getBranch() {
        return branch;
    }

    public void setBranch(BankBranch branch) {
        this.branch = branch;
    }
}
