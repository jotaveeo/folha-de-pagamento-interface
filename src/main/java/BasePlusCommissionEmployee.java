// Figura 10.8: BasePlusCommissionEmployee.java
// Classe BasePlusCommissionEmployee estende a CommissionEmployee.

public class BasePlusCommissionEmployee extends CommissionEmployee {
    private double baseSalary; // salário de base por semana

    // Construtor
    public BasePlusCommissionEmployee(String firstName, String lastName,
            String socialSecurityNumber, double grossSales,
            double commissionRate, double baseSalary) {
        super(firstName, lastName, socialSecurityNumber, grossSales, commissionRate);

        if (baseSalary < 0.0) // valida baseSalary
            throw new IllegalArgumentException("Base salary must be >= 0.0");

        this.baseSalary = baseSalary;
    }

    // Configura o salário-base
    public void setBaseSalary(double baseSalary) {
        if (baseSalary < 0.0) // valida baseSalary
            throw new IllegalArgumentException("Base salary must be >= 0.0");

        this.baseSalary = baseSalary;
    }

    // Retorna o salário-base
    public double getBaseSalary() {
        return baseSalary;
    }

    // Calcula os vencimentos; sobrescreve o método getPaymentAmount em
    // CommissionEmployee
    @Override
    public double getPaymentAmount() {
        return getBaseSalary() + super.getPaymentAmount(); // salário-base + comissão
    }

    // Retorna a representação String do objeto BasePlusCommissionEmployee
    @Override
    public String toString() {
        return String.format("%s %s; %s: $%,.2f",
                "base-salaried", super.toString(), "base salary", getBaseSalary());
    }
} // Fim da classe BasePlusCommissionEmployee
