package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskMtcInfo extends IVIMessage {
    public int info = -1;

    public byte[] compose() {
        return new byte[]{(byte) (this.info & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_MTC_INFO.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.info = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("AskMtcInfo", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.info = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.info = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskMtcInfo(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_MTC_INFO.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("info=");
        stringBuffer.append("0x" + Integer.toHexString(this.info));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskMtcInfo askMtcInfo = (AskMtcInfo) iVIMessage;
            if (askMtcInfo.info >= 0) {
                this.info = askMtcInfo.info;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.info);
    }
}
