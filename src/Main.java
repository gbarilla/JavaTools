import generatefields.*;
import generatefields.MockData.MockItem;
import model.*;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) throws IOException {
        //testRunSimulation();
        generateFullTransacation();
    }

    private static void generateFullTransacation() throws IOException {
        Transacation transacation = new Transacation();
        MockCustomer mockCustomer = new MockCustomer();
        MockTransacationHeader mockTransacationHeader = new MockTransacationHeader();
        TransacationGenerator transacationGenerator = new TransacationGenerator();
        MockItem mockItem = new MockItem();
        MockTotals mockTotals = new MockTotals();

        LocalDateTime transacationOccuring = transacationGenerator.generateShiftTime();
        Operator operator = mockOperater(transacationOccuring);
        TransacationHeader transacationHeader = mockTransacationHeader.generateMockTransacationHeader(transacationOccuring);
        List<Item> itemsList = mockItem.generateMockItems();

        transacation.setTransacationHeader(transacationHeader);
        transacation.setOperator(operator);
        transacation.setCustomer(mockCustomer.generateMockCustomer());
        transacation.setItems(itemsList);
        var test = transacation.getCustomer().getEmail();
        var test2 = transacation.getOperator().getName();
        var test3 = transacation.getItems();
        var test4 = mockTotals.generateTotalsFromItems(itemsList);
        transacation.setTotals(test4);

        System.out.println(test+" Bought "+test3.size()+" items from: "+test2+" for a total of: "+test4.getTotal());
        //transacation.setPayments();
        //transacation.setLoyalty();
        //transacation.setMetadata();
    }

    private static void mockTransacationHeader(LocalDateTime date)
    {
        MockTransacationHeader mockTransacationHeader = new MockTransacationHeader();
        TransacationHeader test = mockTransacationHeader.generateMockTransacationHeader(date);
        System.out.println(test.getTerminalId());
    }

    private static Operator mockOperater(LocalDateTime date) {
        MockOperator operator = new MockOperator();
        Operator mockOperator = operator.generateOperator(date);
        System.out.println(mockOperator.toString());
        return mockOperator;
    }

    private static void testRunSimulation() throws IOException {
        int messagePerMinute = 60;
        int hoursOfOperation = 15; // stores is open from 6am to 9pm everyday
        int totalmessagesPerDay = messagePerMinute*hoursOfOperation*60;//hours open * message per minute * minutes in a hour

        Random random = new Random();
        int totalitemsProcessedCount = 0;
        long startTime = System.nanoTime();
        for(int i = 0; i < totalmessagesPerDay; i ++)
        //Random number generating for processing n number of items in a transacation
        {
            generateFullTransacation();
            totalitemsProcessedCount++;
        }
        long endtime = System.nanoTime();
        long totalTime = endtime - startTime;
        double seconds = (double) totalTime/1_000_000_000.0;
        System.out.println("Ran a total of: "+totalmessagesPerDay);
        System.out.println("Processed a total of items per day: "+totalitemsProcessedCount);
        System.out.println("Total time to do is: "+seconds);
    }
}