package generatefields;
import model.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class MockOperator {

    public Operator mockOperator;
    public TransacationGenerator transacationGenerator;

    public MockOperator()
    {
        mockOperator = new Operator();
        transacationGenerator = new TransacationGenerator();
    }

    public void populateOperator(LocalDateTime date)
    {
        mockOperator.setId(transacationGenerator.generateOperatorId());
        mockOperator.setName(transacationGenerator.generateOperatorName());
        mockOperator.setNumber(transacationGenerator.generateRandomNumber(9999L));
        ShiftData generatedShift = transacationGenerator.generateShift(date);
        mockOperator.setShiftId(generatedShift.getShiftId());
        LocalDateTime shiftStart = generatedShift.getShiftStart();
        String start = shiftStart.atZone(ZoneId.of("UTC")).format(DateTimeFormatter.ISO_INSTANT);
        mockOperator.setShiftStart(start);
    }

    public Operator generateOperator(LocalDateTime date)
    {
        populateOperator(date);
        return mockOperator;
    }

}
