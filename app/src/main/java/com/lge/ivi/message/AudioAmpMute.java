package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AudioAmpMute extends IVIMessage {
    public int ampMute = -1;

    public static final class AmpMute {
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
        return new byte[]{(byte) (this.ampMute & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.AUDIO_AMP_MUTE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.ampMute = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("AudioAmpMute", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.ampMute = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.ampMute = parcel.readInt();
    }

    public AudioAmpMute setAmpMute(int i) {
        this.ampMute = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AudioAmpMute(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.AUDIO_AMP_MUTE.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("ampMute=");
        stringBuffer.append("0x" + Integer.toHexString(this.ampMute));
        stringBuffer.append("(" + AmpMute.valueToString(this.ampMute) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AudioAmpMute audioAmpMute = (AudioAmpMute) iVIMessage;
            if (audioAmpMute.ampMute >= 0) {
                this.ampMute = audioAmpMute.ampMute;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.ampMute);
    }
}
