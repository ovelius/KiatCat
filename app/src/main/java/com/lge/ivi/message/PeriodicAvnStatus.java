package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class PeriodicAvnStatus extends IVIMessage {
    public int battVoltagAd = -1;
    public int carIf1 = -1;
    public int carIf2 = -1;
    public int illPwm = -1;
    public int powerState = -1;
    public int speed = -1;
    public int tempSensorAd11 = -1;
    public int tempSensorAd12 = -1;

    public byte[] compose() {
        return new byte[]{(byte) (this.powerState & 255), (byte) (this.carIf1 & 255), (byte) (this.carIf2 & 255), (byte) (this.speed & 255), (byte) (this.illPwm & 255), (byte) ((this.tempSensorAd11 >>> 8) & 255), (byte) (((this.tempSensorAd11 >>> 0) & 255) << 0), (byte) ((this.tempSensorAd12 >>> 8) & 255), (byte) (((this.tempSensorAd12 >>> 0) & 255) << 0), (byte) ((this.battVoltagAd >>> 8) & 255), (byte) (((this.battVoltagAd >>> 0) & 255) << 0)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.PERIODIC_AVN_STATUS.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.powerState = 0;
        this.carIf1 = 0;
        this.carIf2 = 0;
        this.speed = 0;
        this.illPwm = 0;
        this.tempSensorAd11 = 0;
        this.tempSensorAd12 = 0;
        this.battVoltagAd = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 11) {
            Log.e("PeriodicAvnStatus", "Invalid data size. Expects 11, but " + bArr.length + " is given");
            return false;
        }
        this.powerState = (bArr[0] >>> 0) & 255;
        this.carIf1 = (bArr[1] >>> 0) & 255;
        this.carIf2 = (bArr[2] >>> 0) & 255;
        this.speed = (bArr[3] >>> 0) & 255;
        this.illPwm = (bArr[4] >>> 0) & 255;
        this.tempSensorAd11 = (((bArr[5] >>> 0) & 255) << 8) | (((bArr[6] >>> 0) & 255) << 0);
        this.tempSensorAd12 = (((bArr[7] >>> 0) & 255) << 8) | (((bArr[8] >>> 0) & 255) << 0);
        this.battVoltagAd = (((bArr[9] >>> 0) & 255) << 8) | (((bArr[10] >>> 0) & 255) << 0);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.powerState = parcel.readInt();
        this.carIf1 = parcel.readInt();
        this.carIf2 = parcel.readInt();
        this.speed = parcel.readInt();
        this.illPwm = parcel.readInt();
        this.tempSensorAd11 = parcel.readInt();
        this.tempSensorAd12 = parcel.readInt();
        this.battVoltagAd = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<PeriodicAvnStatus(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.PERIODIC_AVN_STATUS.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("powerState=");
        stringBuffer.append("0x" + Integer.toHexString(this.powerState));
        stringBuffer.append(", ");
        stringBuffer.append("carIf1=");
        stringBuffer.append("0x" + Integer.toHexString(this.carIf1));
        stringBuffer.append(", ");
        stringBuffer.append("carIf2=");
        stringBuffer.append("0x" + Integer.toHexString(this.carIf2));
        stringBuffer.append(", ");
        stringBuffer.append("speed=");
        stringBuffer.append("0x" + Integer.toHexString(this.speed));
        stringBuffer.append(", ");
        stringBuffer.append("illPwm=");
        stringBuffer.append("0x" + Integer.toHexString(this.illPwm));
        stringBuffer.append(", ");
        stringBuffer.append("tempSensorAd11=");
        stringBuffer.append("0x" + Integer.toHexString(this.tempSensorAd11));
        stringBuffer.append(", ");
        stringBuffer.append("tempSensorAd12=");
        stringBuffer.append("0x" + Integer.toHexString(this.tempSensorAd12));
        stringBuffer.append(", ");
        stringBuffer.append("battVoltagAd=");
        stringBuffer.append("0x" + Integer.toHexString(this.battVoltagAd));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            PeriodicAvnStatus periodicAvnStatus = (PeriodicAvnStatus) iVIMessage;
            if (periodicAvnStatus.powerState >= 0) {
                this.powerState = periodicAvnStatus.powerState;
            }
            if (periodicAvnStatus.carIf1 >= 0) {
                this.carIf1 = periodicAvnStatus.carIf1;
            }
            if (periodicAvnStatus.carIf2 >= 0) {
                this.carIf2 = periodicAvnStatus.carIf2;
            }
            if (periodicAvnStatus.speed >= 0) {
                this.speed = periodicAvnStatus.speed;
            }
            if (periodicAvnStatus.illPwm >= 0) {
                this.illPwm = periodicAvnStatus.illPwm;
            }
            if (periodicAvnStatus.tempSensorAd11 >= 0) {
                this.tempSensorAd11 = periodicAvnStatus.tempSensorAd11;
            }
            if (periodicAvnStatus.tempSensorAd12 >= 0) {
                this.tempSensorAd12 = periodicAvnStatus.tempSensorAd12;
            }
            if (periodicAvnStatus.battVoltagAd >= 0) {
                this.battVoltagAd = periodicAvnStatus.battVoltagAd;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.powerState);
        parcel.writeInt(this.carIf1);
        parcel.writeInt(this.carIf2);
        parcel.writeInt(this.speed);
        parcel.writeInt(this.illPwm);
        parcel.writeInt(this.tempSensorAd11);
        parcel.writeInt(this.tempSensorAd12);
        parcel.writeInt(this.battVoltagAd);
    }
}
