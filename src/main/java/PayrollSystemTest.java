// Figura 10.9: PayrollSystemTest.java
// Programa de teste da hierarquia Employee.

public class PayrollSystemTest {
    public static void main(String[] args) {
        // Cria objetos de subclasse
        SalariedEmployee salariedEmployee = new SalariedEmployee("John", "Smith", "111-11-1111", 800.00);
        HourlyEmployee hourlyEmployee = new HourlyEmployee("Karen", "Price", "222-22-2222", 16.75, 40);
        CommissionEmployee commissionEmployee = new CommissionEmployee("Sue", "Jones", "333-33-3333", 10000, .06);
        BasePlusCommissionEmployee basePlusCommissionEmployee = new BasePlusCommissionEmployee("Bob", "Lewis",
                "444-44-4444", 5000, .04, 300);

        System.out.println("Employees processed individually:");

        // Exibe o salário de cada empregado
        System.out.printf("%n%s%n%s: $%,.2f%n%n",
                salariedEmployee, "earned", salariedEmployee.getPaymentAmount());
        System.out.printf("%s%n%s: $%,.2f%n%n",
                hourlyEmployee, "earned", hourlyEmployee.getPaymentAmount());
        System.out.printf("%s%n%s: $%,.2f%n%n",
                commissionEmployee, "earned", commissionEmployee.getPaymentAmount());
        System.out.printf("%s%n%s: $%,.2f%n%n",
                basePlusCommissionEmployee, "earned", basePlusCommissionEmployee.getPaymentAmount());

        // Cria um array Employee de quatro elementos
        Employee[] employees = new Employee[4];

        // Inicializa o array com Employees
        employees[0] = salariedEmployee;
        employees[1] = hourlyEmployee;
        employees[2] = commissionEmployee;
        employees[3] = basePlusCommissionEmployee;

        System.out.printf("Employees processed polymorphically:%n%n");

        // Processa genericamente cada elemento no array employees
        for (Employee currentEmployee : employees) {
            System.out.println(currentEmployee); // Invoca toString

            // Determina se o elemento é um BasePlusCommissionEmployee
            if (currentEmployee instanceof BasePlusCommissionEmployee) {
                // Downcast da referência de Employee para referência a
                // BasePlusCommissionEmployee
                BasePlusCommissionEmployee employee = (BasePlusCommissionEmployee) currentEmployee;

                employee.setBaseSalary(1.10 * employee.getBaseSalary()); // Aumento de 10% no salário-base

                System.out.printf(
                        "new base salary with 10%% increase is: $%,.2f%n",
                        employee.getBaseSalary());
            } // Fim do if

            // Exibe o salário do empregado
            System.out.printf("earned $%,.2f%n%n", currentEmployee.getPaymentAmount());
        } // Fim do for

        // Obtém o nome do tipo de cada objeto no array employees
        for (int j = 0; j < employees.length; j++) {
            System.out.printf("Employee %d is a %s%n", j, employees[j].getClass().getName());
        } // Fim do for
    } // Fim de main
} // Fim da classe PayrollSystemTest
