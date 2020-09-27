package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class MicomUpgradeStartResponse extends IVIMessage {
    public int response = -1;

    public static final class  Response {
        public static final int ERROR = 127;
        public static final int NORMAL = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NORMAL";
                case 127:
                    return "ERROR";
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
        return eIVIMessage.MICOM_UPGRADE_START_RESPONSE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.response = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("MicomUpgradeStartResponse", "Invalid data size. Expects 1, but " + bArr.length + " is given");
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
        stringBuffer.append("<MicomUpgradeStartResponse(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.MICOM_UPGRADE_START_RESPONSE.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("response=");
        stringBuffer.append("0x" + Integer.toHexString(this.response));
        stringBuffer.append("(" + Response.valueToString(this.response) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            MicomUpgradeStartResponse micomUpgradeStartResponse = (MicomUpgradeStartResponse) iVIMessage;
            if (micomUpgradeStartResponse.response >= 0) {
                this.response = micomUpgradeStartResponse.response;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.response);
    }
}
