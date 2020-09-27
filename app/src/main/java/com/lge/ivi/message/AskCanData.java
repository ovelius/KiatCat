package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskCanData extends IVIMessage {
    public int canId = -1;

    public byte[] compose() {
        return new byte[]{(byte) ((this.canId >>> 8) & 255), (byte) (((this.canId >>> 0) & 255) << 0)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_CAN_DATA.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.canId = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 2) {
            Log.e("AskCanData", "Invalid data size. Expects 2, but " + bArr.length + " is given");
            return false;
        }
        this.canId = (((bArr[0] >>> 0) & 255) << 8) | (((bArr[1] >>> 0) & 255) << 0);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.canId = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskCanData(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_CAN_DATA.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("canId=");
        stringBuffer.append("0x" + Integer.toHexString(this.canId));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskCanData askCanData = (AskCanData) iVIMessage;
            if (askCanData.canId >= 0) {
                this.canId = askCanData.canId;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.canId);
    }
}
