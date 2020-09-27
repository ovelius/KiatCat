package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class RadioPresetDelete extends IVIMessage {
    public int band = -1;
    public int presetNum = -1;

    public static final class Band {

        /* renamed from: AM */
        public static final int f675AM = 3;
        public static final int FM1 = 1;
        public static final int FM2 = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 1:
                    return "FM1";
                case 2:
                    return "FM2";
                case 3:
                    return "AM";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.band & 255), (byte) (this.presetNum & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.RADIO_PRESET_DELETE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.band = 0;
        this.presetNum = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 2) {
            Log.e("RadioPresetDelete", "Invalid data size. Expects 2, but " + bArr.length + " is given");
            return false;
        }
        this.band = (bArr[0] >>> 0) & 255;
        this.presetNum = (bArr[1] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.band = parcel.readInt();
        this.presetNum = parcel.readInt();
    }

    public RadioPresetDelete setBand(int i) {
        this.band = i;
        return this;
    }

    public RadioPresetDelete setPresetNum(int i) {
        this.presetNum = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<RadioPresetDelete(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.RADIO_PRESET_DELETE.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("band=");
        stringBuffer.append("0x" + Integer.toHexString(this.band));
        stringBuffer.append("(" + Band.valueToString(this.band) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("presetNum=");
        stringBuffer.append("0x" + Integer.toHexString(this.presetNum));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            RadioPresetDelete radioPresetDelete = (RadioPresetDelete) iVIMessage;
            if (radioPresetDelete.band >= 0) {
                this.band = radioPresetDelete.band;
            }
            if (radioPresetDelete.presetNum >= 0) {
                this.presetNum = radioPresetDelete.presetNum;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.band);
        parcel.writeInt(this.presetNum);
    }
}
