package generatefields;

import model.ShiftData;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TransacationGenerator {

    private static final Random random = new Random();
    private static int operatorIdCounter=0;

    public <T> T getRandomItem(List<T> items)
    {
        if(items == null || items.isEmpty())
        {
            throw new IllegalArgumentException("List of fields cannot be empty or null");
        }
        int randomIndex = random.nextInt(items.size());
        return items.get(randomIndex);
    }

    public String generateOperatorId()
    {
        StringBuilder employeeStandardPrexfix = new StringBuilder("EMP-");
        operatorIdCounter++;
        employeeStandardPrexfix.append(operatorIdCounter);
        return employeeStandardPrexfix.toString();
    }

    public String generateName(String filePath)
    {
        //TODO: HUGELY inefficient. Reading csv every time it tries to get name.
        //TODO: Pass just the index to get the item. Later
        List<String> names = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {
                // Skip header row
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                String firstName = line.trim();
                if (!firstName.isEmpty()) {
                    names.add(firstName);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return getRandomItem(names);
    }

    public String generateOperatorName()
    {
        String firstNameFilePath = "src/generatefields/MockData/FirstNames.csv";
        String lastNameFilePath = "src/generatefields/MockData/LastNames.csv";
        String operatorFirstName = generateName(firstNameFilePath);
        String operatorLastName = generateName(lastNameFilePath);
        return operatorFirstName + " " + operatorLastName;
    }

    public String generateRandomNumber(Long bound)
    {
        Long randomIndex = random.nextLong(bound);
        return String.valueOf(randomIndex);
    }

    public int generateNumber(int bound)
    {
        return random.nextInt(bound);
    }

    public LocalDateTime generateShiftTime()
    {
        LocalDate today = LocalDate.now();
        int randomHour = random.nextInt(24);
        int randomMinute = random.nextInt(60);
        LocalTime randomTimeToday = LocalTime.of(randomHour,randomMinute);
        return LocalDateTime.of(today,randomTimeToday);
    }

    public String generateShiftIds(LocalDateTime shiftStart)
    {
        String period = shiftStart.getHour() < 12 ? "AM" : "PM";
        String dateStr = shiftStart.format(DateTimeFormatter.ofPattern("MMDD"));
        return "SHIFT-"+ period + "-" +
                dateStr;
    }

    // Convenience method to generate both at once
    public ShiftData generateShift(LocalDateTime date) {
        String shiftId = generateShiftIds(date);
        return new ShiftData(shiftId, date);
    }

    public String getRandomTransactionType() {
        double rand = random.nextDouble();

        if (rand < 0.80) {
            return TRANSACATIONTYPE.SALE.toString();        // 80% sales
        } else if (rand < 0.90) {
            return TRANSACATIONTYPE.REFUND.toString();      // 10% refunds
        } else if (rand < 0.97) {
            return TRANSACATIONTYPE.RETURN.toString();      // 7% returns
        } else if (rand < 0.99) {
            return TRANSACATIONTYPE.EXCHANGE.toString();    // 2% exchanges
        } else {
            return TRANSACATIONTYPE.VOID.toString();        // 1% voids
        }
    }


    public String getRandomLoyaltyTier() {
        double rand = random.nextDouble();

        if (rand < 0.75) {
            return LOYALTYTIER.BRONZE.toString();
        } else if (rand < 0.90) {
            return LOYALTYTIER.SILVER.toString();
        } else if (rand < 0.97) {
            return LOYALTYTIER.GOLD.toString();
        } else
            return LOYALTYTIER.ELITE.toString();
    }


    public String generateEmail(String name)
    {
        String emailPrefix = name.toLowerCase().replace(" ",".");
        return emailPrefix+"@gmail.com";

    }

    public String generatePhoneNumber() {
        Random random = new Random();

        int areaCode = random.nextInt(900) + 100;   // 100-999
        int prefix = random.nextInt(900) + 100;      // 100-999
        int lineNumber = random.nextInt(10000);      // 0000-9999

        return String.format("(%03d) %03d-%04d", areaCode, prefix, lineNumber);
    }


}
