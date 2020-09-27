package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class MsgSelfProgramResponse extends IVIMessage {
    public int packetNoHigh = -1;
    public int packetNoLow = -1;
    public int response = -1;

    public static final class Response {
        public static final int ERROR = 127;

        /* renamed from: OK */
        public static final int f669OK = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OK";
                case 127:
                    return "ERROR";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.response & 255), (byte) (this.packetNoHigh & 255), (byte) (this.packetNoLow & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.MSG_SELF_PROGRAM_RESPONSE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.response = 0;
        this.packetNoHigh = 0;
        this.packetNoLow = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 3) {
            Log.e("MsgSelfProgramResponse", "Invalid data size. Expects 3, but " + bArr.length + " is given");
            return false;
        }
        this.response = (bArr[0] >>> 0) & 255;
        this.packetNoHigh = (bArr[1] >>> 0) & 255;
        this.packetNoLow = (bArr[2] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.response = parcel.readInt();
        this.packetNoHigh = parcel.readInt();
        this.packetNoLow = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<MsgSelfProgramResponse(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.MSG_SELF_PROGRAM_RESPONSE.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("response=");
        stringBuffer.append("0x" + Integer.toHexString(this.response));
        stringBuffer.append("(" + Response.valueToString(this.response) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("packetNoHigh=");
        stringBuffer.append("0x" + Integer.toHexString(this.packetNoHigh));
        stringBuffer.append(", ");
        stringBuffer.append("packetNoLow=");
        stringBuffer.append("0x" + Integer.toHexString(this.packetNoLow));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            MsgSelfProgramResponse msgSelfProgramResponse = (MsgSelfProgramResponse) iVIMessage;
            if (msgSelfProgramResponse.response >= 0) {
                this.response = msgSelfProgramResponse.response;
            }
            if (msgSelfProgramResponse.packetNoHigh >= 0) {
                this.packetNoHigh = msgSelfProgramResponse.packetNoHigh;
            }
            if (msgSelfProgramResponse.packetNoLow >= 0) {
                this.packetNoLow = msgSelfProgramResponse.packetNoLow;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.response);
        parcel.writeInt(this.packetNoHigh);
        parcel.writeInt(this.packetNoLow);
    }
}
