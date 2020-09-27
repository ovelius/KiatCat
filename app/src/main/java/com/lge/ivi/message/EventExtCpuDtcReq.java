package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class EventExtCpuDtcReq extends IVIMessage {
    public int period = -1;
    public int response = -1;

    public static final class Response {
        public static final int ALL_DIAG_START = 0;
        public static final int BT_DIAG = 4;
        public static final int CAN_NODE_DIAG = 7;
        public static final int DIAG_END = 1;
        public static final int GPS_DIAG = 3;
        public static final int SPK_DIAG = 6;
        public static final int USB_DIAG = 5;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "ALL_DIAG_START";
                case 1:
                    return "DIAG_END";
                case 3:
                    return "GPS_DIAG";
                case 4:
                    return "BT_DIAG";
                case 5:
                    return "USB_DIAG";
                case 6:
                    return "SPK_DIAG";
                case 7:
                    return "CAN_NODE_DIAG";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = (this.response == 0 || this.response == 5) ? new byte[2] : new byte[1];
        bArr[0] = (byte) (this.response & 255);
        if (bArr.length == 2) {
            bArr[1] = (byte) (this.period & 255);
        }
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.EVENT_EXT_CPU_DTC_REQ.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.response = 0;
        this.period = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i == 1 || i == 2) {
            this.response = (bArr[0] >>> 0) & 255;
            if (i == 2) {
                this.period = (bArr[1] >>> 0) & 255;
            }
            return true;
        }
        Log.e("EventExtCpuDtcReq", "Invalid data size. Expects 1 or 2, but " + bArr.length + " is given");
        return false;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.response = parcel.readInt();
        this.period = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<EventExtCpuDtcReq(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.EVENT_EXT_CPU_DTC_REQ.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("response=");
        stringBuffer.append("0x" + Integer.toHexString(this.response));
        stringBuffer.append("(" + Response.valueToString(this.response) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("period=");
        stringBuffer.append("0x" + Integer.toHexString(this.period));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            EventExtCpuDtcReq eventExtCpuDtcReq = (EventExtCpuDtcReq) iVIMessage;
            if (eventExtCpuDtcReq.response >= 0) {
                this.response = eventExtCpuDtcReq.response;
            }
            if (eventExtCpuDtcReq.period >= 0) {
                this.period = eventExtCpuDtcReq.period;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.response);
        parcel.writeInt(this.period);
    }
}
