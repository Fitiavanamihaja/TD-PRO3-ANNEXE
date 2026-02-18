package invoice.service;
import .invoice.repository.InvoiceRepository;

public class InvoiceService {

    private final InvoiceRepository repository = new InvoiceRepository();

    public void getInvoiceTotal(int id) {
        repository.getInvoiceTotal(id);
    }
}
