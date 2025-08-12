package org.example;

import com.pharma.BatchInfo.BatchVO;
import com.pharma.BatchInfo.BatchDao;

public class Main {
    public static void main(String[] args) {

                try {
                    BatchVO batch = new BatchVO();
                    batch.setBatchCode("BTC_1235");
                    batch.setMedicineCode("MC_301");
                    batch.setWeight(600);
                    batch.setPrice(1200.50);
                    batch.setMedicineTypeCode("T");
                    batch.setRefrigeration(true);
                    batch.setShippingCharge(1000.00);
                    batch.setCareLevel("H");


                    BatchDao dao = new BatchDao();
                    boolean success = dao.addDetails(batch);

                    System.out.println(" Batch Successfully Added in the System"+batch);
                } catch (Exception e) {
                    System.err.println(" Error: " + e.getMessage());
                }
            }
}