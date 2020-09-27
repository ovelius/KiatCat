package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskDtcReadRequest extends IVIMessage {
    public int dtcMode = -1;

    public static final class DtcMode {
        public static final int ALL = 0;
        public static final int AMP = 2;

        /* renamed from: HU */
        public static final int f505HU = 1;
        public static final int IBOX = 3;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "ALL";
                case 1:
                    return "HU";
                case 2:
                    return "AMP";
                case 3:
                    return "IBOX";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.dtcMode & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_DTC_READ_REQUEST.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.dtcMode = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("AskDtcReadRequest", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.dtcMode = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.dtcMode = parcel.readInt();
    }

    public AskDtcReadRequest setDtcMode(int i) {
        this.dtcMode = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskDtcReadRequest(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_DTC_READ_REQUEST.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("dtcMode=");
        stringBuffer.append("0x" + Integer.toHexString(this.dtcMode));
        stringBuffer.append("(" + DtcMode.valueToString(this.dtcMode) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskDtcReadRequest askDtcReadRequest = (AskDtcReadRequest) iVIMessage;
            if (askDtcReadRequest.dtcMode >= 0) {
                this.dtcMode = askDtcReadRequest.dtcMode;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.dtcMode);
    }
}
