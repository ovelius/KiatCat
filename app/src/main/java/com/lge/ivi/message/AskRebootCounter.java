package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskRebootCounter extends IVIMessage {
    public int counter = -1;

    public byte[] compose() {
        return new byte[]{(byte) (this.counter & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_REBOOT_COUNTER.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.counter = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("AskRebootCounter", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.counter = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.counter = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskRebootCounter(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_REBOOT_COUNTER.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("counter=");
        stringBuffer.append("0x" + Integer.toHexString(this.counter));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskRebootCounter askRebootCounter = (AskRebootCounter) iVIMessage;
            if (askRebootCounter.counter >= 0) {
                this.counter = askRebootCounter.counter;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.counter);
    }
}
