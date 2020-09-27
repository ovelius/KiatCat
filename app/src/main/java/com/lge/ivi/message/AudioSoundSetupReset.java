package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AudioSoundSetupReset extends IVIMessage {
    public byte[] compose() {
        return null;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.AUDIO_SOUND_SETUP_RESET.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
    }

    public boolean parse(byte[] bArr, int i) {
        if (i == 0) {
            return true;
        }
        Log.e("AudioSoundSetupReset", "Invalid data size. Expects 0, but " + bArr.length + " is given");
        return false;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AudioSoundSetupReset(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.AUDIO_SOUND_SETUP_RESET.getID()));
        stringBuffer.append("): ");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
    }
}
