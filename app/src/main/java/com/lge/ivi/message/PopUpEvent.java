package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class PopUpEvent extends IVIMessage {
    public int etc = -1;
    public int popup = -1;

    public static final class Popup {
        public static final int LOGIC_ON_START = 1;
        public static final int LOGIC_ON_TIME_OFF = 2;
        public static final int LOW_VOLTAGE_DETECT = 3;
        public static final int NOT_DEFINE = 0;
        public static final int POPUP_CLEAR = 4;
        public static final int THERMAL_DETECT = 5;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOT_DEFINE";
                case 1:
                    return "LOGIC_ON_START";
                case 2:
                    return "LOGIC_ON_TIME_OFF";
                case 3:
                    return "LOW_VOLTAGE_DETECT";
                case 4:
                    return "POPUP_CLEAR";
                case 5:
                    return "THERMAL_DETECT";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.popup & 255), (byte) ((this.etc >>> 8) & 255), (byte) (((this.etc >>> 0) & 255) << 0)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.POP_UP_EVENT.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.popup = 0;
        this.etc = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 3) {
            Log.e("PopUpEvent", "Invalid data size. Expects 3, but " + bArr.length + " is given");
            return false;
        }
        this.popup = (bArr[0] >>> 0) & 255;
        this.etc = (((bArr[1] >>> 0) & 255) << 8) | (((bArr[2] >>> 0) & 255) << 0);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.popup = parcel.readInt();
        this.etc = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<PopUpEvent(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.POP_UP_EVENT.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("popup=");
        stringBuffer.append("0x" + Integer.toHexString(this.popup));
        stringBuffer.append("(" + Popup.valueToString(this.popup) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("etc=");
        stringBuffer.append("0x" + Integer.toHexString(this.etc));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            PopUpEvent popUpEvent = (PopUpEvent) iVIMessage;
            if (popUpEvent.popup >= 0) {
                this.popup = popUpEvent.popup;
            }
            if (popUpEvent.etc >= 0) {
                this.etc = popUpEvent.etc;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.popup);
        parcel.writeInt(this.etc);
    }
}
