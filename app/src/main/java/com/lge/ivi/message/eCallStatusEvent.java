package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class eCallStatusEvent extends IVIMessage {
    public int status = -1;

    public static final class Status {
        public static final int ECALL_MODE = 1;
        public static final int ECALL_TEST_MODE = 2;
        public static final int NORMAL_MODE = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NORMAL_MODE";
                case 1:
                    return "ECALL_MODE";
                case 2:
                    return "ECALL_TEST_MODE";
                case 3:
                    return "RESERVED";
                case 4:
                    return "RESERVED";
                case 5:
                    return "RESERVED";
                case 6:
                    return "RESERVED";
                case 7:
                    return "INVALID";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[0] = (byte) ((this.status & 7) << 0);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ECALL_STATUS_EVENT.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.status = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("eCallStatusEvent", "Invalid data size. Expected 8 legnth, but " + bArr.length + " is given");
        }
        this.status = (bArr[0] >>> 0) & 7;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.status = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<eCallStatusEvent(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ECALL_STATUS_EVENT.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("status=");
        stringBuffer.append("0x" + Integer.toHexString(this.status));
        stringBuffer.append("(" + Status.valueToString(this.status) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            eCallStatusEvent ecallstatusevent = (eCallStatusEvent) iVIMessage;
            if (ecallstatusevent.status >= 0) {
                this.status = ecallstatusevent.status;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.status);
    }
}
