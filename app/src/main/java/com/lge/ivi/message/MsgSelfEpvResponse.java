package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class MsgSelfEpvResponse extends IVIMessage {
    public int boot = -1;

    public static final class  Boot {
        public static final int BOOT_0 = 0;
        public static final int BOOT_1 = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "BOOT_0";
                case 1:
                    return "BOOT_1";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.boot & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.MSG_SELF_EPV_RESPONSE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.boot = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("MsgSelfEpvResponse", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.boot = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.boot = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<MsgSelfEpvResponse(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.MSG_SELF_EPV_RESPONSE.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("boot=");
        stringBuffer.append("0x" + Integer.toHexString(this.boot));
        stringBuffer.append("(" + Boot.valueToString(this.boot) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            MsgSelfEpvResponse msgSelfEpvResponse = (MsgSelfEpvResponse) iVIMessage;
            if (msgSelfEpvResponse.boot >= 0) {
                this.boot = msgSelfEpvResponse.boot;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.boot);
    }
}
