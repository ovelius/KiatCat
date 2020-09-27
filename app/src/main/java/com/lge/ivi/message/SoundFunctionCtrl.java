package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class SoundFunctionCtrl extends IVIMessage {
    public int mode = -1;
    public int onOff = -1;

    public static final class Mode {
        public static final int LOUDNESS = 0;
        public static final int PARAMETRIC_EQ = 1;
        public static final int POWER_BASS = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "LOUDNESS";
                case 1:
                    return "PARAMETRIC_EQ";
                case 2:
                    return "POWER_BASS";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public static final class OnOff {
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f679ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.mode & 255), (byte) (this.onOff & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.SOUND_FUNCTION_CTRL.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.mode = 0;
        this.onOff = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 2) {
            Log.e("SoundFunctionCtrl", "Invalid data size. Expects 2, but " + bArr.length + " is given");
            return false;
        }
        this.mode = (bArr[0] >>> 0) & 255;
        this.onOff = (bArr[1] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.mode = parcel.readInt();
        this.onOff = parcel.readInt();
    }

    public SoundFunctionCtrl setMode(int i) {
        this.mode = i;
        return this;
    }

    public SoundFunctionCtrl setOnOff(int i) {
        this.onOff = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<SoundFunctionCtrl(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.SOUND_FUNCTION_CTRL.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("mode=");
        stringBuffer.append("0x" + Integer.toHexString(this.mode));
        stringBuffer.append("(" + Mode.valueToString(this.mode) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("onOff=");
        stringBuffer.append("0x" + Integer.toHexString(this.onOff));
        stringBuffer.append("(" + OnOff.valueToString(this.onOff) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            SoundFunctionCtrl soundFunctionCtrl = (SoundFunctionCtrl) iVIMessage;
            if (soundFunctionCtrl.mode >= 0) {
                this.mode = soundFunctionCtrl.mode;
            }
            if (soundFunctionCtrl.onOff >= 0) {
                this.onOff = soundFunctionCtrl.onOff;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.mode);
        parcel.writeInt(this.onOff);
    }
}
