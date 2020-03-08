package com.lge.ivi.greencar.Tele;

public class DistanceType {
    protected Integer unit;
    protected Double value;

    public DistanceType() {
    }

    public DistanceType(Double d, Integer num) {
        this.value = d;
        this.unit = num;
    }

    public Integer getUnit() {
        return this.unit;
    }

    public Double getValue() {
        return this.value;
    }

    public void setUnit(Integer num) {
        this.unit = num;
    }

    public void setValue(Double d) {
        this.value = d;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(512);
        stringBuffer.append("\n");
        stringBuffer.append("value[").append(this.value).append("]");
        stringBuffer.append(", \n");
        stringBuffer.append("unit[").append(this.unit).append("]");
        stringBuffer.append("\n");
        return stringBuffer.toString();
    }
}
