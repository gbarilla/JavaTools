package generatefields;

import generatefields.MockData.MockStoreAddress;
import model.MockStoreData;
import model.StoreAddress;
import model.TransacationHeader;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class MockTransacationHeader {
    private TransacationHeader transacationHeader;
    private TransacationGenerator transacationGenerator;
    private MockStoreAddress mockStoreAddress;

    public MockTransacationHeader()
    {
        transacationHeader = new TransacationHeader();
        transacationGenerator = new TransacationGenerator();
        mockStoreAddress = new MockStoreAddress();
    }

    public TransacationHeader generateMockTransacationHeader(LocalDateTime date)
    {
        UUID uuid = UUID.randomUUID();
        List<MockStoreData> possibleStores = mockStoreAddress.generateStoreAddress();

        String terminalPrefix = "POS-";
        String registerPrefix = "REG-";
        String posValue = transacationGenerator.generateRandomNumber(999L);
        MockStoreData store = transacationGenerator.getRandomItem(possibleStores);

        String type = transacationGenerator.getRandomTransactionType();
        transacationHeader.setTransacationType(type);

        String transactionDate = date.format(DateTimeFormatter.ISO_LOCAL_DATE);
        String transactionTime = date.format(DateTimeFormatter.ISO_LOCAL_TIME);
        String timestamp = date
                .atZone(ZoneId.of("UTC"))
                .format(DateTimeFormatter.ISO_INSTANT);

        transacationHeader.setTransacationId(uuid.toString());
        transacationHeader.setStoreId(store.getStoreId());
        transacationHeader.setStoreName(store.getStoreName());
        transacationHeader.setStoreAddress(store.getStoreAddress());
        transacationHeader.setTerminalId(terminalPrefix+posValue);
        transacationHeader.setRegisterId(registerPrefix+posValue);
        transacationHeader.setTransacationDate(transactionDate);
        transacationHeader.setTranscationTime(transactionTime);
        transacationHeader.setTimestamp(timestamp);

        return transacationHeader;
    }


}
