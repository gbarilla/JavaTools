package model;

public class TransacationHeader {
    String transacationId;
    String storeId;
    String storeName;
    StoreAddress storeAddress;
    String terminalId;
    String registerId;
    String transacationType;
    String transacationDate;
    String transcationTime;
    String timestamp;

    public String getTransacationId() {
        return transacationId;
    }

    public void setTransacationId(String transacationId) {
        this.transacationId = transacationId;
    }

    public String getStoreId() {
        return storeId;
    }

    public void setStoreId(String storeId) {
        this.storeId = storeId;
    }

    public String getStoreName() {
        return storeName;
    }

    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

    public StoreAddress getStoreAddress() {
        return storeAddress;
    }

    public void setStoreAddress(StoreAddress storeAddress) {
        this.storeAddress = storeAddress;
    }

    public String getTerminalId() {
        return terminalId;
    }

    public void setTerminalId(String terminalId) {
        this.terminalId = terminalId;
    }

    public String getRegisterId() {
        return registerId;
    }

    public void setRegisterId(String registerId) {
        this.registerId = registerId;
    }

    public String getTransacationType() {
        return transacationType;
    }

    public void setTransacationType(String transacationType) {
        this.transacationType = transacationType;
    }

    public String getTransacationDate() {
        return transacationDate;
    }

    public void setTransacationDate(String transacationDate) {
        this.transacationDate = transacationDate;
    }

    public String getTranscationTime() {
        return transcationTime;
    }

    public void setTranscationTime(String transcationTime) {
        this.transcationTime = transcationTime;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }
}
