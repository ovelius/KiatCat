package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class EtcTemperatureUnitSet extends IVIMessage {
    public int unit = -1;

    public static final class Unit {

        /* renamed from: C */
        public static final int f646C = 0;

        /* renamed from: F */
        public static final int f647F = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "C";
                case 1:
                    return "F";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.unit & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ETC_TEMPERATURE_UNIT_SET.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.unit = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("EtcTemperatureUnitSet", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.unit = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.unit = parcel.readInt();
    }

    public EtcTemperatureUnitSet setUnit(int i) {
        this.unit = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<EtcTemperatureUnitSet(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ETC_TEMPERATURE_UNIT_SET.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("unit=");
        stringBuffer.append("0x" + Integer.toHexString(this.unit));
        stringBuffer.append("(" + Unit.valueToString(this.unit) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            EtcTemperatureUnitSet etcTemperatureUnitSet = (EtcTemperatureUnitSet) iVIMessage;
            if (etcTemperatureUnitSet.unit >= 0) {
                this.unit = etcTemperatureUnitSet.unit;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.unit);
    }
}
