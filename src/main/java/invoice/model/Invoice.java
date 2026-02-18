package invoice.model;

public class Invoice {

        private int id;
        private String reference;
        private String status;

        public Invoice() {}

        public Invoice(int id, String reference, String status) {
            this.id = id;
            this.reference = reference;
            this.status = status;
        }

        // getters & setters
    }

}
