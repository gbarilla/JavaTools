package model;

import java.util.List;

public class Transacation {
    TransacationHeader transacationHeader;
    Operator operator;
    Customer customer;
    List<Item> items;
    Totals totals;
    Payments payments;
    Loyalty loyalty;
    Metadata metadata;

    public TransacationHeader getTransacationHeader() {
        return transacationHeader;
    }

    public void setTransacationHeader(TransacationHeader transacationHeader) {
        this.transacationHeader = transacationHeader;
    }

    public Operator getOperator() {
        return operator;
    }

    public void setOperator(Operator operator) {
        this.operator = operator;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<Item> getItems() {
        return items;
    }

    public void setItems(List<Item> items) {
        this.items = items;
    }

    public Totals getTotals() {
        return totals;
    }

    public void setTotals(Totals totals) {
        this.totals = totals;
    }

    public Payments getPayments() {
        return payments;
    }

    public void setPayments(Payments payments) {
        this.payments = payments;
    }

    public Loyalty getLoyalty() {
        return loyalty;
    }

    public void setLoyalty(Loyalty loyalty) {
        this.loyalty = loyalty;
    }

    public Metadata getMetadata() {
        return metadata;
    }

    public void setMetadata(Metadata metadata) {
        this.metadata = metadata;
    }
}
