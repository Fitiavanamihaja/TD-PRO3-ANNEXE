package invoice.model;


    public class InvoiceLine {

        private int id;
        private int invoiceId;
        private String description;
        private int quantity;
        private BigDecimal unitPrice;

        public InvoiceLine() {}

        public InvoiceLine(int id, int invoiceId, String description,
                           int quantity, BigDecimal unitPrice) {
            this.id = id;
            this.invoiceId = invoiceId;
            this.description = description;
            this.quantity = quantity;
            this.unitPrice = unitPrice;
        }

        // getters & setters
    }

}
