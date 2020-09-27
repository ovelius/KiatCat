package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class EventExtCpuDtcFinish extends IVIMessage {
    public int response = -1;

    public static final class Response {
        public static final int FINISH = 1;
        public static final int STOP = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 1:
                    return "FINISH";
                case 2:
                    return "STOP";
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
        return eIVIMessage.EVENT_EXT_CPU_DTC_FINISH.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.response = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("EventExtCpuDtcFinish", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.response = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.response = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<EventExtCpuDtcFinish(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.EVENT_EXT_CPU_DTC_FINISH.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("response=");
        stringBuffer.append("0x" + Integer.toHexString(this.response));
        stringBuffer.append("(" + Response.valueToString(this.response) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            EventExtCpuDtcFinish eventExtCpuDtcFinish = (EventExtCpuDtcFinish) iVIMessage;
            if (eventExtCpuDtcFinish.response >= 0) {
                this.response = eventExtCpuDtcFinish.response;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.response);
    }
}
