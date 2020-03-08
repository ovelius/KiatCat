package com.lge.ivi.greencar.Tele;

public class DrvDistance {
    protected DistanceType distanceType;
    protected Integer type;

    public DrvDistance() {
    }

    public DrvDistance(Integer num, DistanceType distanceType2) {
        this.type = num;
        this.distanceType = distanceType2;
    }

    public DistanceType getDistanceType() {
        return this.distanceType;
    }

    public Integer getType() {
        return this.type;
    }

    public void setDistanceType(DistanceType distanceType2) {
        this.distanceType = distanceType2;
    }

    public void setType(Integer num) {
        this.type = num;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(512);
        stringBuffer.append("\n");
        stringBuffer.append("type[").append(this.type).append("]");
        stringBuffer.append(", \n");
        stringBuffer.append("distanceType[").append(this.distanceType).append("]");
        stringBuffer.append("\n");
        return stringBuffer.toString();
    }
}
