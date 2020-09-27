package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class SoundBeepOffset extends IVIMessage {
    public int beepOffset = -1;

    public byte[] compose() {
        return new byte[]{(byte) (this.beepOffset & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.SOUND_BEEP_OFFSET.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.beepOffset = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("SoundBeepOffset", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.beepOffset = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.beepOffset = parcel.readInt();
    }

    public SoundBeepOffset setBeepOffset(int i) {
        this.beepOffset = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<SoundBeepOffset(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.SOUND_BEEP_OFFSET.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("beepOffset=");
        stringBuffer.append("0x" + Integer.toHexString(this.beepOffset));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            SoundBeepOffset soundBeepOffset = (SoundBeepOffset) iVIMessage;
            if (soundBeepOffset.beepOffset >= 0) {
                this.beepOffset = soundBeepOffset.beepOffset;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.beepOffset);
    }
}
