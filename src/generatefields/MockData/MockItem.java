package generatefields.MockData;

import model.Item;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MockItem {
    private Item item;
    private static Random random;

    public MockItem ()
    {
        item = new Item();
        random = new Random();
    }

    public Item generateMockItem() throws IOException {
        String filePath = "src/generatefields/MockData/MockItems.csv";
        return getRandomItemFromCSV(filePath,1895);
    }

    public List<Item> generateMockItems() throws IOException {
        ArrayList<Item> items = new ArrayList<>();
        int numberOfItems=random.nextInt(10);
        for(int i = 0; i < numberOfItems; i++)
        {
            items.add(generateMockItem());
        }
        return items;

    }

    public Item getRandomItemFromCSV(String filePath, int totalRows) throws IOException {
        // Generate random row number (skip header, so 1 to totalRows-1)
        int randomRow = random.nextInt(totalRows - 1) + 1;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            int currentRow = 0;

            // Skip to the random row
            while ((line = br.readLine()) != null) {
                if (currentRow == randomRow) {
                    // Parse only this line
                    return parseItemFromCSV(line);
                }
                currentRow++;
            }
        }

        throw new IOException("Could not read row " + randomRow);
    }

    private Item parseItemFromCSV(String line) {
        String[] fields = line.split(",");

        Item item = new Item();
        item.setSku(fields[0]);
        item.setUpc(fields[1]);
        item.setVendorCode(fields[2]);
        item.setDescription(fields[3]);
        item.setDepartment(fields[4]);
        System.out.println("HERE IS THE ERRRRRORRRRRR!!!!:  "+item.getDescription()+",");
        item.setCategory(fields[5]);
        item.setQuantity(Double.parseDouble(fields[6]));
        item.setUnit(fields[7]);
        item.setUnitPrice(Double.parseDouble(fields[8]));
        item.setRegularPrice(Double.parseDouble(fields[9]));
        item.setDiscountAmount(Double.parseDouble(fields[10]));
        item.setLineTotal(Double.parseDouble(fields[11]));
        item.setTaxable(Boolean.parseBoolean(fields[12]));
        item.setTaxRate(Double.parseDouble(fields[13]));
        item.setTaxAmount(Double.parseDouble(fields[14]));
        item.setWeightedItem(Boolean.parseBoolean(fields[15]));


        return item;
    }


}
