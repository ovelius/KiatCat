package com.lge.ivi.greencar.Tele;

public class TargetSOC {
    protected DrvDistance dte;
    protected Integer plugType;
    protected Integer targetSOClevel;

    public TargetSOC() {
    }

    public TargetSOC(Integer num, Integer num2, DrvDistance drvDistance) {
        this.plugType = num;
        this.targetSOClevel = num2;
        this.dte = drvDistance;
    }

    public DrvDistance getDte() {
        return this.dte;
    }

    public Integer getPlugType() {
        return this.plugType;
    }

    public Integer getTargetSOClevel() {
        return this.targetSOClevel;
    }

    public void setDte(DrvDistance drvDistance) {
        this.dte = drvDistance;
    }

    public void setPlugType(Integer num) {
        this.plugType = num;
    }

    public void setTargetSOClevel(Integer num) {
        this.targetSOClevel = num;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(512);
        stringBuffer.append("\n");
        stringBuffer.append("plugType[").append(this.plugType).append("]");
        stringBuffer.append(", \n");
        stringBuffer.append("targetSOClevel[").append(this.targetSOClevel).append("]");
        stringBuffer.append(", \n");
        stringBuffer.append("dte[").append(this.dte).append("]");
        stringBuffer.append("\n");
        return stringBuffer.toString();
    }
}
