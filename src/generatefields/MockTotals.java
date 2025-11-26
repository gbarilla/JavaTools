package generatefields;

import model.Item;
import model.Totals;

import java.util.List;

public class MockTotals {
    Totals totals;

    public MockTotals()
    {
        totals = new Totals();
    }

    public Totals generateTotalsFromItems(List<Item> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Items list cannot be null or empty");
        }

        Totals totals = new Totals();

        // 1. Item count
        totals.setItemCount(items.size());

        // 2. Total quantity
        double totalQuantity = items.stream()
                .mapToDouble(Item::getQuantity)
                .sum();
        totals.setTotalQuantity(roundToTwoDecimals(totalQuantity));

        // 3. Subtotal BEFORE discounts (quantity × regularPrice)
        double subtotal = items.stream()
                .mapToDouble(item -> item.getQuantity() * item.getRegularPrice())
                .sum();
        totals.setSubtotal(roundToTwoDecimals(subtotal));

        // 4. Total discounts
        double totalDiscounts = items.stream()
                .mapToDouble(Item::getDiscountAmount)
                .sum();
        totals.setTotalDiscounts((int) totalDiscounts);

        // 5. Subtotal AFTER discounts (use lineTotal which should already have discount applied)
        double subtotalAfterDiscounts = items.stream()
                .mapToDouble(Item::getLineTotal)
                .sum();
        totals.setSubtotalAfterDiscounts(roundToTwoDecimals(subtotalAfterDiscounts));

        // 6. Taxable amount (sum of lineTotals for taxable items)
        double taxableAmount = items.stream()
                .filter(Item::isTaxable)
                .mapToDouble(Item::getLineTotal)
                .sum();
        totals.setTaxableAmount(roundToTwoDecimals(taxableAmount));

        // 7. Tax (sum of taxAmount for taxable items)
        double tax = items.stream()
                .filter(Item::isTaxable)
                .mapToDouble(Item::getTaxAmount)
                .sum();
        totals.setTax(roundToTwoDecimals(tax));

        // 8. Total (subtotal after discounts + tax)
        double total = subtotalAfterDiscounts + tax;
        totals.setTotal(roundToTwoDecimals(total));

        // 9. Balance due
        totals.setBalanceDue(roundToTwoDecimals(total));

        return totals;
    }

    private double roundToTwoDecimals(double value) {
        return Math.round(value * 100.0) / 100.0;
    }


}
