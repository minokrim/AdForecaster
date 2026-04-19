package adsForcaster.demo.entity;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "campaigns")

public class Campaign {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    
    private Long id;
    private String name;
    private BigDecimal budget;
    private boolean status;

    
    public Campaign() {
    }

    
    public Campaign(Long id, String name, BigDecimal budget, boolean status) {
        this.id = id;
        this.name = name;
        this.budget = budget;
        this.status = status;
    }


    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public BigDecimal getBudget() {
        return budget;
    }
    public void setBudget(BigDecimal budget) {
        this.budget = budget;
    }
    public boolean isStatus() {
        return status;
    }
    public void setStatus(boolean status) {
        this.status = status;
    }


    @Override
    public String toString() {
        return "Campaign [id=" + id + ", name=" + name + ", budget=" + budget + ", status=" + status + "]";
    }


}
