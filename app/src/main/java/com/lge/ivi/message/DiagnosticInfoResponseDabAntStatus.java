package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class DiagnosticInfoResponseDabAntStatus extends IVIMessage {
    public int antOpen = -1;
    public int antShort = -1;

    public static final class AntOpen {
        public static final int NORMAL = 0;
        public static final int OPEN = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NORMAL";
                case 1:
                    return "OPEN";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class AntShort {
        public static final int NORMAL = 0;
        public static final int SHORT = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NORMAL";
                case 1:
                    return "SHORT";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.antOpen & 255), (byte) (this.antShort & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.DIAGNOSTIC_INFO_RESPONSE_DAB_ANT_STATUS.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.antOpen = 0;
        this.antShort = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 2) {
            Log.e("DiagnosticInfoResponseDabAntStatus", "Invalid data size. Expects 2, but " + bArr.length + " is given");
            return false;
        }
        this.antOpen = (bArr[0] >>> 0) & 255;
        this.antShort = (bArr[1] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.antOpen = parcel.readInt();
        this.antShort = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<DiagnosticInfoResponseDabAntStatus(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.DIAGNOSTIC_INFO_RESPONSE_DAB_ANT_STATUS.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("antOpen=");
        stringBuffer.append("0x" + Integer.toHexString(this.antOpen));
        stringBuffer.append("(" + AntOpen.valueToString(this.antOpen) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("antShort=");
        stringBuffer.append("0x" + Integer.toHexString(this.antShort));
        stringBuffer.append("(" + AntShort.valueToString(this.antShort) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            DiagnosticInfoResponseDabAntStatus diagnosticInfoResponseDabAntStatus = (DiagnosticInfoResponseDabAntStatus) iVIMessage;
            if (diagnosticInfoResponseDabAntStatus.antOpen >= 0) {
                this.antOpen = diagnosticInfoResponseDabAntStatus.antOpen;
            }
            if (diagnosticInfoResponseDabAntStatus.antShort >= 0) {
                this.antShort = diagnosticInfoResponseDabAntStatus.antShort;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.antOpen);
        parcel.writeInt(this.antShort);
    }
}
