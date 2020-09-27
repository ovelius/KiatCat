package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskDtcClearRequest extends IVIMessage {
    public int dtcMode = -1;

    public static final class DtcMode {
        public static final int ALL = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "ALL";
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
        return eIVIMessage.ASK_DTC_CLEAR_REQUEST.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.dtcMode = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("AskDtcClearRequest", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.dtcMode = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.dtcMode = parcel.readInt();
    }

    public AskDtcClearRequest setDtcMode(int i) {
        this.dtcMode = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskDtcClearRequest(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_DTC_CLEAR_REQUEST.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("dtcMode=");
        stringBuffer.append("0x" + Integer.toHexString(this.dtcMode));
        stringBuffer.append("(" + DtcMode.valueToString(this.dtcMode) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskDtcClearRequest askDtcClearRequest = (AskDtcClearRequest) iVIMessage;
            if (askDtcClearRequest.dtcMode >= 0) {
                this.dtcMode = askDtcClearRequest.dtcMode;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.dtcMode);
    }
}
