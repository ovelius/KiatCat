package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class GwDatcP5 extends IVIMessage {
    public int datcAmbientTempC = -1;
    public int datcAmbientTempF = -1;

    public static final class DatcAmbientTempC {
        public static final int INVALID = 255;
        public static final int OFF = 0;
        public static final int SENSOR_ERROR = 254;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 254:
                    return "SENSOR_ERROR";
                case 255:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class DatcAmbientTempF {
        public static final int INVALID = 255;
        public static final int OFF = 0;
        public static final int SENSOR_ERROR = 254;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 254:
                    return "SENSOR_ERROR";
                case 255:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) (this.datcAmbientTempC & 255);
        bArr[2] = (byte) (this.datcAmbientTempF & 255);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.GW_DATC_P_5.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.datcAmbientTempC = 255;
        this.datcAmbientTempF = 255;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("GwDatcP5", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.datcAmbientTempC = (bArr[0] >>> 0) & 255;
        this.datcAmbientTempF = (bArr[2] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.datcAmbientTempC = parcel.readInt();
        this.datcAmbientTempF = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<GwDatcP5(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.GW_DATC_P_5.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("datcAmbientTempC=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcAmbientTempC));
        stringBuffer.append("(" + DatcAmbientTempC.valueToString(this.datcAmbientTempC) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("datcAmbientTempF=");
        stringBuffer.append("0x" + Integer.toHexString(this.datcAmbientTempF));
        stringBuffer.append("(" + DatcAmbientTempF.valueToString(this.datcAmbientTempF) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            GwDatcP5 gwDatcP5 = (GwDatcP5) iVIMessage;
            if (gwDatcP5.datcAmbientTempC >= 0) {
                this.datcAmbientTempC = gwDatcP5.datcAmbientTempC;
            }
            if (gwDatcP5.datcAmbientTempF >= 0) {
                this.datcAmbientTempF = gwDatcP5.datcAmbientTempF;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.datcAmbientTempC);
        parcel.writeInt(this.datcAmbientTempF);
    }
}
