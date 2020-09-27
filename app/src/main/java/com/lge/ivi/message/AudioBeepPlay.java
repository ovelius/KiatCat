package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AudioBeepPlay extends IVIMessage {
    public int beepSoundType = -1;

    public static final class BeepSoundType {
        public static final int ETC = 2;
        public static final int NEGATIVE_BEEP = 0;
        public static final int TOUCH_BEEP = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "NEGATIVE_BEEP";
                case 1:
                    return "TOUCH_BEEP";
                case 2:
                    return "ETC";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.beepSoundType & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.AUDIO_BEEP_PLAY.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.beepSoundType = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("AudioBeepPlay", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.beepSoundType = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.beepSoundType = parcel.readInt();
    }

    public AudioBeepPlay setBeepSoundType(int i) {
        this.beepSoundType = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AudioBeepPlay(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.AUDIO_BEEP_PLAY.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("beepSoundType=");
        stringBuffer.append("0x" + Integer.toHexString(this.beepSoundType));
        stringBuffer.append("(" + BeepSoundType.valueToString(this.beepSoundType) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AudioBeepPlay audioBeepPlay = (AudioBeepPlay) iVIMessage;
            if (audioBeepPlay.beepSoundType >= 0) {
                this.beepSoundType = audioBeepPlay.beepSoundType;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.beepSoundType);
    }
}
