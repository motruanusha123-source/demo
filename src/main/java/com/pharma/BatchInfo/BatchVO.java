package com.pharma.BatchInfo;

public class BatchVO {

    private String batchCode;
    private String medicineCode;
    private int weight;
    private double price;
    private String medicineTypeCode;
    private boolean refrigeration;
    private double shippingCharge;
    private String careLevel;

    // Getters and setters
    public String getBatchCode() { return batchCode; }
    public void setBatchCode(String batchCode) { this.batchCode = batchCode; }

    public String getMedicineCode() { return medicineCode; }
    public void setMedicineCode(String medicineCode) { this.medicineCode = medicineCode; }

    public int getWeight() { return weight; }
    public void setWeight(int weight) { this.weight = weight; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getMedicineTypeCode() { return medicineTypeCode; }
    public void setMedicineTypeCode(String medicineTypeCode) { this.medicineTypeCode = medicineTypeCode; }

    public boolean isRefrigeration() { return refrigeration; }
    public void setRefrigeration(boolean refrigeration) { this.refrigeration = refrigeration; }

    public double getShippingCharge() {
        return shippingCharge;
    }
    public void setShippingCharge(double shippingCharge) {
        this.shippingCharge = shippingCharge;
    }

    public String getCareLevel() { return careLevel; }
    public void setCareLevel(String careLevel) { this.careLevel = careLevel; }

    @Override
    public String toString() {
        return "BatchVO{" +
                "batchCode='" + batchCode + '\'' +
                ", medicineCode='" + medicineCode + '\'' +
                ", weight=" + weight +
                ", price=" + price +
                ", medicineTypeCode='" + medicineTypeCode + '\'' +
                ", refrigeration=" + refrigeration +
                ", shippingCharge=" + shippingCharge +
                ", careLevel='" + careLevel + '\'' +
                '}';
    }
}


