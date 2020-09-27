package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class CtrlDtcAckFromMain extends IVIMessage {
    public int response = -1;

    public static final class Response {
        public static final int FINISHED = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 1:
                    return "FINISHED";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.response & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.CTRL_DTC_ACK_FROM_MAIN.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.response = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("CtrlDtcAckFromMain", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.response = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.response = parcel.readInt();
    }

    public CtrlDtcAckFromMain setResponse(int i) {
        this.response = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<CtrlDtcAckFromMain(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.CTRL_DTC_ACK_FROM_MAIN.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("response=");
        stringBuffer.append("0x" + Integer.toHexString(this.response));
        stringBuffer.append("(" + Response.valueToString(this.response) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            CtrlDtcAckFromMain ctrlDtcAckFromMain = (CtrlDtcAckFromMain) iVIMessage;
            if (ctrlDtcAckFromMain.response >= 0) {
                this.response = ctrlDtcAckFromMain.response;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.response);
    }
}
