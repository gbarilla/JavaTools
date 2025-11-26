package generatefields;

import model.Customer;

public class MockCustomer {
    TransacationGenerator transacationGenerator;

    public MockCustomer()
    {
        transacationGenerator = new TransacationGenerator();
    }

    public Customer generateMockCustomer()
    {
        Customer customer = new Customer();
        String customerId = "CUST-"+ transacationGenerator.generateRandomNumber(999999L);
        String customerName = transacationGenerator.generateOperatorName();
        String customerEmail = transacationGenerator.generateEmail(customerName);
        String customerPhone = transacationGenerator.generatePhoneNumber();

        customer.setLoyaltyCardNumber(transacationGenerator.generateRandomNumber(9999999999999L));
        customer.setLoyaltyPoints(transacationGenerator.generateNumber(9999));
        customer.setLoyaltyTier(transacationGenerator.getRandomLoyaltyTier());

        customer.setId(customerId);
        customer.setName(customerName);
        customer.setEmail(customerEmail);
        customer.setPhone(customerPhone);

        return customer;
    }
}
