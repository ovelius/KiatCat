package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class RadioAntennaSet extends IVIMessage {
    public int tuner = -1;

    public static final class Tuner {
        public static final int MAIN = 1;
        public static final int MAIN_SUB = 0;
        public static final int SUB = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "MAIN_SUB";
                case 1:
                    return "MAIN";
                case 2:
                    return "SUB";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.tuner & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.RADIO_ANTENNA_SET.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.tuner = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("RadioAntennaSet", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.tuner = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.tuner = parcel.readInt();
    }

    public RadioAntennaSet setTuner(int i) {
        this.tuner = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<RadioAntennaSet(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.RADIO_ANTENNA_SET.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("tuner=");
        stringBuffer.append("0x" + Integer.toHexString(this.tuner));
        stringBuffer.append("(" + Tuner.valueToString(this.tuner) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            RadioAntennaSet radioAntennaSet = (RadioAntennaSet) iVIMessage;
            if (radioAntennaSet.tuner >= 0) {
                this.tuner = radioAntennaSet.tuner;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.tuner);
    }
}
