package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskDtcClearResponse extends IVIMessage {
    public int clearStatus = -1;
    public int dtcMode = -1;

    public static final class ClearStatus {
        public static final int NOK = 0;

        /* renamed from: OK */
        public static final int f504OK = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NOK";
                case 1:
                    return "OK";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.dtcMode & 255), (byte) (this.clearStatus & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_DTC_CLEAR_RESPONSE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.dtcMode = 0;
        this.clearStatus = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 2) {
            Log.e("AskDtcClearResponse", "Invalid data size. Expects 2, but " + bArr.length + " is given");
            return false;
        }
        this.dtcMode = (bArr[0] >>> 0) & 255;
        this.clearStatus = (bArr[1] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.dtcMode = parcel.readInt();
        this.clearStatus = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskDtcClearResponse(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_DTC_CLEAR_RESPONSE.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("dtcMode=");
        stringBuffer.append("0x" + Integer.toHexString(this.dtcMode));
        stringBuffer.append(", ");
        stringBuffer.append("clearStatus=");
        stringBuffer.append("0x" + Integer.toHexString(this.clearStatus));
        stringBuffer.append("(" + ClearStatus.valueToString(this.clearStatus) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskDtcClearResponse askDtcClearResponse = (AskDtcClearResponse) iVIMessage;
            if (askDtcClearResponse.dtcMode >= 0) {
                this.dtcMode = askDtcClearResponse.dtcMode;
            }
            if (askDtcClearResponse.clearStatus >= 0) {
                this.clearStatus = askDtcClearResponse.clearStatus;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.dtcMode);
        parcel.writeInt(this.clearStatus);
    }
}
