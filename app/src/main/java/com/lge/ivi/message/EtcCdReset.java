package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class EtcCdReset extends IVIMessage {
    public int time = -1;

    public byte[] compose() {
        return new byte[]{(byte) (this.time & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ETC_CD_RESET.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.time = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("EtcCdReset", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.time = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.time = parcel.readInt();
    }

    public EtcCdReset setTime(int i) {
        this.time = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<EtcCdReset(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ETC_CD_RESET.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("time=");
        stringBuffer.append("0x" + Integer.toHexString(this.time));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            EtcCdReset etcCdReset = (EtcCdReset) iVIMessage;
            if (etcCdReset.time >= 0) {
                this.time = etcCdReset.time;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.time);
    }
}
