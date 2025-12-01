# 💼 Sistema de Folha de Pagamento com Interfaces em Java

Sistema de folha de pagamento polimórfico que demonstra o uso de **interfaces** em Java, processando pagamentos para funcionários e faturas através da interface `Payable`.

## 📚 Conceitos Implementados

- ✅ **Interface Payable** - Contrato para objetos pagáveis
- ✅ **Polimorfismo** - Processamento uniforme de objetos diferentes
- ✅ **Hierarquia de Classes** - Employee como classe abstrata
- ✅ **Implementação de Interface** - Invoice e Employee implementam Payable

## 🏗️ Estrutura do Projeto

```
src/main/java/
├── Payable.java                    # Interface principal
├── Invoice.java                    # Fatura (implementa Payable)
├── Employee.java                   # Classe abstrata (implementa Payable)
├── SalariedEmployee.java           # Funcionário assalariado
├── HourlyEmployee.java             # Funcionário horista
├── CommissionEmployee.java         # Funcionário comissionado
├── BasePlusCommissionEmployee.java # Comissionado + salário base
├── PayableInterfaceTest.java      # Teste da interface
└── PayrollSystemTest.java          # Teste do sistema completo
```

## 🔍 Diagrama de Classes

```
                    Interface Payable
                   ┌─────────────────┐
                   │ getPaymentAmount│
                   └────────┬────────┘
                            │
            ┌───────────────┴───────────────┐
            │                               │
      ┌─────▼──────┐                 ┌─────▼──────┐
      │  Invoice   │                 │  Employee  │
      │            │                 │ (abstrata) │
      │ Calcula:   │                 └─────┬──────┘
      │ qtd × preço│                       │
      └────────────┘         ┌─────────────┼─────────────┐
                            │             │             │
                    ┌───────▼───┐  ┌──────▼──────┐  ┌──▼──────┐
                    │ Salaried  │  │   Hourly    │  │Commission│
                    │ Employee  │  │  Employee   │  │ Employee │
                    └───────────┘  └─────────────┘  └────┬─────┘
                                                          │
                                                  ┌───────▼────────┐
                                                  │  BasePlus      │
                                                  │  Commission    │
                                                  │  Employee      │
                                                  └────────────────┘
```

## 🚀 Como Executar

### Pré-requisitos
- Java JDK 8 ou superior
- Maven (opcional)

### Compilação

```bash
# Navegar até a pasta src/main/java
cd src/main/java

# Compilar todos os arquivos
javac *.java
```

### Execução dos Testes

```bash
# Teste da Interface Payable
java PayableInterfaceTest

# Teste do Sistema de Folha de Pagamento
java PayrollSystemTest
```

### Usando Maven

```bash
# Compilar
mvn clean compile

# Executar testes
mvn exec:java -Dexec.mainClass="PayableInterfaceTest"
mvn exec:java -Dexec.mainClass="PayrollSystemTest"
```

## 💡 Como Funciona

### Interface Payable

Define um contrato que todas as classes pagáveis devem seguir:

```java
public interface Payable {
    double getPaymentAmount();
}
```

### Classes que Implementam

**Invoice (Fatura)**
```java
@Override
public double getPaymentAmount() {
    return quantity * pricePerItem;
}
```

**SalariedEmployee (Funcionário Assalariado)**
```java
@Override
public double getPaymentAmount() {
    return weeklySalary;
}
```

**HourlyEmployee (Funcionário Horista)**
```java
@Override
public double getPaymentAmount() {
    return hours <= 40 ? wage * hours : 40 * wage + (hours - 40) * wage * 1.5;
}
```

**CommissionEmployee (Funcionário Comissionado)**
```java
@Override
public double getPaymentAmount() {
    return commissionRate * grossSales;
}
```

## 📊 Exemplo de Saída

### PayableInterfaceTest
```
Invoices and Employees processed polymorphically:

invoice: 
part number: 01234 (seat) 
quantity: 2 
price per item: $375,00
payment due: $750,00

salaried employee: John Smith
social security number: 111-11-1111
weekly salary: $800,00
payment due: $800,00
```

### PayrollSystemTest
```
Employees processed polymorphically:

salaried employee: John Smith
social security number: 111-11-1111
weekly salary: $800,00
earned $800,00

hourly employee: Karen Price
social security number: 222-22-2222
hourly wage: $16,75; hours worked: 40,00
earned $670,00
```

## 🎯 Objetivos de Aprendizado

Este projeto demonstra:

1. **Declaração de Interfaces** - Como criar contratos em Java
2. **Implementação de Interfaces** - Como classes cumprem contratos
3. **Polimorfismo de Interface** - Tratar objetos diferentes uniformemente
4. **Classes Abstratas** - Combinar herança com interfaces
5. **Hierarquia de Classes** - Organizar código de forma eficiente

## 📖 Referência

Baseado no **Capítulo 10** (Polimorfismo e Interfaces) do livro:
> **Java: Como Programar** - 8ª Edição  
> Autores: Paul Deitel & Harvey Deitel  
> Seção 10.9 - Incorporando a Herança e as Interfaces

## 🔧 Tecnologias

- Java 8+
- Maven
- POO (Programação Orientada a Objetos)

## 📝 Licença

Projeto educacional para fins de aprendizado de Java e POO.

## 👨‍💻 Autor

Desenvolvido como atividade acadêmica sobre Polimorfismo e Interfaces em Java.

---

⭐ **Dica**: Este projeto é excelente para entender como interfaces permitem que classes não relacionadas compartilhem comportamentos comuns através de polimorfismo!
