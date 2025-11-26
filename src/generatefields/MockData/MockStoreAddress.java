package generatefields.MockData;

import model.MockStoreData;
import model.StoreAddress;

import java.util.ArrayList;
import java.util.List;

public class MockStoreAddress {
   public List<MockStoreData> generateStoreAddress()
   {
       ArrayList<MockStoreData> storeAddresses = new ArrayList<>();

       MockStoreData sd1 = new MockStoreData();
       MockStoreData sd2 = new MockStoreData();
       MockStoreData sd3 = new MockStoreData();

       String street1 = "233 S. Wacker Dr.";
       String street2 = "600 E. Grand Ave.";
       String street3 = "835 N. Michigan Ave.";
       String city = "Chicago";
       String state = "IL";
       String zip1 = "60611";
       String zip2 = "60609";
       String zip3 = "60652";
       String phone1="(312-526-9863)";
       String phone2="(312-634-0519)";
       String phone3="(312-729-2458)";
       String StoreId1 = "STORE-0001";
       String StoreId2 = "STORE-0002";
       String StoreId3 = "STORE-0003";
       String StoreName1 = "SEARS GROCERY";
       String StoreName2 = "NAVY BLUE GOODS";
       String storeName3 = "WATER'S AND BARNES MARKET";

       StoreAddress sa1 = new StoreAddress();
       sa1.setStreet(street1);
       sa1.setCity(city);
       sa1.setState(state);
       sa1.setZip(zip1);
       sa1.setPhone(phone1);

       StoreAddress sa2 = new StoreAddress();
       sa2.setStreet(street2);
       sa2.setCity(city);
       sa2.setState(state);
       sa2.setZip(zip2);
       sa2.setPhone(phone2);

       StoreAddress sa3 = new StoreAddress();
       sa3.setStreet(street3);
       sa3.setCity(city);
       sa3.setState(state);
       sa3.setZip(zip3);
       sa3.setPhone(phone3);

       sd1.setStoreAddress(sa1);
       sd1.setStoreId(StoreId1);
       sd1.setStoreName(StoreName1);

       sd2.setStoreAddress(sa2);
       sd2.setStoreId(StoreId2);
       sd2.setStoreName(StoreName2);

       sd3.setStoreAddress(sa3);
       sd3.setStoreId(StoreId3);
       sd3.setStoreName(storeName3);

       storeAddresses.add(sd1);
       storeAddresses.add(sd2);
       storeAddresses.add(sd3);

       return storeAddresses;
   }
}
