package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class SoundSourceCtrl extends IVIMessage {
    public int freq = -1;

    public byte[] compose() {
        return new byte[]{(byte) ((this.freq >>> 8) & 255), (byte) (((this.freq >>> 0) & 255) << 0)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.SOUND_SOURCE_CTRL.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.freq = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 2) {
            Log.e("SoundSourceCtrl", "Invalid data size. Expects 2, but " + bArr.length + " is given");
            return false;
        }
        this.freq = (((bArr[0] >>> 0) & 255) << 8) | (((bArr[1] >>> 0) & 255) << 0);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.freq = parcel.readInt();
    }

    public SoundSourceCtrl setFreq(int i) {
        this.freq = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<SoundSourceCtrl(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.SOUND_SOURCE_CTRL.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("freq=");
        stringBuffer.append("0x" + Integer.toHexString(this.freq));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            SoundSourceCtrl soundSourceCtrl = (SoundSourceCtrl) iVIMessage;
            if (soundSourceCtrl.freq >= 0) {
                this.freq = soundSourceCtrl.freq;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.freq);
    }
}
