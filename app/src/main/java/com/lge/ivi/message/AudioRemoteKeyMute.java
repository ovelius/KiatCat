package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AudioRemoteKeyMute extends IVIMessage {
    public int remoconMute = -1;

    public final static class RemoconMute {
        public static final int MUTE_OFF = 0;
        public static final int MUTE_ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "MUTE_OFF";
                case 1:
                    return "MUTE_ON";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.remoconMute & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.AUDIO_REMOTE_KEY_MUTE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.remoconMute = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("AudioRemoteKeyMute", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.remoconMute = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.remoconMute = parcel.readInt();
    }

    public AudioRemoteKeyMute setRemoconMute(int i) {
        this.remoconMute = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AudioRemoteKeyMute(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.AUDIO_REMOTE_KEY_MUTE.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("remoconMute=");
        stringBuffer.append("0x" + Integer.toHexString(this.remoconMute));
        stringBuffer.append("(" + RemoconMute.valueToString(this.remoconMute) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AudioRemoteKeyMute audioRemoteKeyMute = (AudioRemoteKeyMute) iVIMessage;
            if (audioRemoteKeyMute.remoconMute >= 0) {
                this.remoconMute = audioRemoteKeyMute.remoconMute;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.remoconMute);
    }
}
