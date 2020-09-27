package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AudioSetupCtrl extends IVIMessage {
    public int function = -1;
    public int value = -1;

    public static final class Function {
        public static final int BALANCE = 3;
        public static final int BALANCE_FADER_CENTER = 6;
        public static final int BASS = 0;
        public static final int BASS_MID_TREBLE_CENTER = 5;
        public static final int BEEP = 10;
        public static final int FADER = 4;
        public static final int MID = 1;
        public static final int NAVI_GUIDE_PRIOR_MODE = 13;
        public static final int SDVC = 8;
        public static final int START_UP_MAX_VOLUME_STEP = 12;
        public static final int START_UP_MIN_VOLUME_STEP = 11;
        public static final int SURROUND = 9;
        public static final int TREBLE = 2;
        public static final int VARIABLE_EQ = 7;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "BASS";
                case 1:
                    return "MID";
                case 2:
                    return "TREBLE";
                case 3:
                    return "BALANCE";
                case 4:
                    return "FADER";
                case 5:
                    return "BASS_MID_TREBLE_CENTER";
                case 6:
                    return "BALANCE_FADER_CENTER";
                case 7:
                    return "VARIABLE_EQ";
                case 8:
                    return "SDVC";
                case 9:
                    return "SURROUND";
                case 10:
                    return "BEEP";
                case 11:
                    return "START_UP_MIN_VOLUME_STEP";
                case 12:
                    return "START_UP_MAX_VOLUME_STEP";
                case 13:
                    return "NAVI_GUIDE_PRIOR_MODE";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class Value {
        public static final int BEATS_ON = 33;
        public static final int CONCERT = 192;
        public static final int NORMAL = 64;
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f516ON = 1;
        public static final int POWER = 128;
        public static final int QLS_AUDIENCE = 18;
        public static final int QLS_ON = 17;
        public static final int VIP_ON = 49;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                case 17:
                    return "QLS_ON";
                case 18:
                    return "QLS_AUDIENCE";
                case 33:
                    return "BEATS_ON";
                case 49:
                    return "VIP_ON";
                case 64:
                    return "NORMAL";
                case 128:
                    return "POWER";
                case 192:
                    return "CONCERT";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.function & 255), (byte) (this.value & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.AUDIO_SETUP_CTRL.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.function = 0;
        this.value = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 2) {
            Log.e("AudioSetupCtrl", "Invalid data size. Expects 2, but " + bArr.length + " is given");
            return false;
        }
        this.function = (bArr[0] >>> 0) & 255;
        this.value = (bArr[1] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.function = parcel.readInt();
        this.value = parcel.readInt();
    }

    public AudioSetupCtrl setFunction(int i) {
        this.function = i;
        return this;
    }

    public AudioSetupCtrl setValue(int i) {
        this.value = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AudioSetupCtrl(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.AUDIO_SETUP_CTRL.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("function=");
        stringBuffer.append("0x" + Integer.toHexString(this.function));
        stringBuffer.append("(" + Function.valueToString(this.function) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("value=");
        stringBuffer.append("0x" + Integer.toHexString(this.value));
        stringBuffer.append("(" + Value.valueToString(this.value) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AudioSetupCtrl audioSetupCtrl = (AudioSetupCtrl) iVIMessage;
            if (audioSetupCtrl.function >= 0) {
                this.function = audioSetupCtrl.function;
            }
            if (audioSetupCtrl.value >= 0) {
                this.value = audioSetupCtrl.value;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.function);
        parcel.writeInt(this.value);
    }
}
