// Figura 10.12: Invoice.java
// Classe Invoice que implementa Payable.

public class Invoice implements Payable {
    private final String partNumber; // Número da peça
    private final String partDescription; // Descrição da peça
    private int quantity; // Quantidade de itens
    private double pricePerItem; // Preço por item

    // Construtor
    public Invoice(String partNumber, String partDescription, int quantity, double pricePerItem) {
        if (quantity < 0) // Valida quantidade
            throw new IllegalArgumentException("Quantity must be >= 0");

        if (pricePerItem < 0.0) // Valida preço por item
            throw new IllegalArgumentException("Price per item must be >= 0");

        this.quantity = quantity;
        this.partNumber = partNumber;
        this.partDescription = partDescription;
        this.pricePerItem = pricePerItem;
    } // Fim do construtor

    // Obtém o número da peça
    public String getPartNumber() {
        return partNumber;
    }

    // Obtém a descrição
    public String getPartDescription() {
        return partDescription;
    }

    // Configura a quantidade
    public void setQuantity(int quantity) {
        if (quantity < 0) // Valida quantidade
            throw new IllegalArgumentException("Quantity must be >= 0");

        this.quantity = quantity;
    }

    // Obtém a quantidade
    public int getQuantity() {
        return quantity;
    }

    // Configura o preço por item
    public void setPricePerItem(double pricePerItem) {
        if (pricePerItem < 0.0) // Valida preço por item
            throw new IllegalArgumentException("Price per item must be >= 0");

        this.pricePerItem = pricePerItem;
    }

    // Obtém o preço por item
    public double getPricePerItem() {
        return pricePerItem;
    }

    // Retorna a representação de String do objeto Invoice
    @Override
    public String toString() {
        return String.format("%s: %n%s: %s (%s) %n%s: %d %n%s: $%,.2f",
                "invoice", "part number", getPartNumber(), getPartDescription(),
                "quantity", getQuantity(), "price per item", getPricePerItem());
    }

    // Método requerido para executar o contrato com a interface Payable
    @Override
    public double getPaymentAmount() {
        return getQuantity() * getPricePerItem(); // Calcula o custo total
    }
} // Fim da classe Invoice
