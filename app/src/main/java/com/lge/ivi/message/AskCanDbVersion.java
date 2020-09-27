package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskCanDbVersion extends IVIMessage {
    public int high = -1;
    public int low = -1;
    public int mid = -1;

    public byte[] compose() {
        return new byte[]{(byte) (this.high & 255), (byte) (this.mid & 255), (byte) (this.low & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_CAN_DB_VERSION.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.high = 0;
        this.mid = 0;
        this.low = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 3) {
            Log.e("AskCanDbVersion", "Invalid data size. Expects 3, but " + bArr.length + " is given");
            return false;
        }
        this.high = (bArr[0] >>> 0) & 255;
        this.mid = (bArr[1] >>> 0) & 255;
        this.low = (bArr[2] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.high = parcel.readInt();
        this.mid = parcel.readInt();
        this.low = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskCanDbVersion(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_CAN_DB_VERSION.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("high=");
        stringBuffer.append("0x" + Integer.toHexString(this.high));
        stringBuffer.append(", ");
        stringBuffer.append("mid=");
        stringBuffer.append("0x" + Integer.toHexString(this.mid));
        stringBuffer.append(", ");
        stringBuffer.append("low=");
        stringBuffer.append("0x" + Integer.toHexString(this.low));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskCanDbVersion askCanDbVersion = (AskCanDbVersion) iVIMessage;
            if (askCanDbVersion.high >= 0) {
                this.high = askCanDbVersion.high;
            }
            if (askCanDbVersion.mid >= 0) {
                this.mid = askCanDbVersion.mid;
            }
            if (askCanDbVersion.low >= 0) {
                this.low = askCanDbVersion.low;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.high);
        parcel.writeInt(this.mid);
        parcel.writeInt(this.low);
    }
}
