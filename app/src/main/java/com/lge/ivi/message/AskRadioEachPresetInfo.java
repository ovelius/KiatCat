package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskRadioEachPresetInfo extends IVIMessage {
    public int band = -1;
    public int freq = -1;
    public int index = -1;

    /* renamed from: pi */
    public int f509pi = -1;
    public int presetIndex = -1;

    /* renamed from: ps */
    public byte[] f510ps;

    public static final class Band {
        public static final int FM1 = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 1:
                    return "FM1";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        byte[] bArr = this.band == 1 ? new byte[15] : new byte[5];
        bArr[0] = (byte) (this.band & 255);
        bArr[1] = (byte) (this.presetIndex & 255);
        bArr[2] = (byte) ((this.freq >>> 8) & 255);
        bArr[3] = (byte) (((this.freq >>> 0) & 255) << 0);
        bArr[4] = (byte) (this.index & 255);
        if (bArr.length == 15) {
            bArr[5] = (byte) ((this.f509pi >>> 8) & 255);
            bArr[6] = (byte) (((this.f509pi >>> 0) & 255) << 0);
            if (this.f510ps != null) {
                System.arraycopy(this.f510ps, 0, bArr, 7, 8);
            }
        }
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_RADIO_EACH_PRESET_INFO.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.band = 0;
        this.presetIndex = 0;
        this.freq = 0;
        this.index = 0;
        this.f509pi = 0;
        this.f510ps = null;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i == 5 || i == 15) {
            this.band = (bArr[0] >>> 0) & 255;
            this.presetIndex = (bArr[1] >>> 0) & 255;
            this.freq = (((bArr[2] >>> 0) & 255) << 8) | (((bArr[3] >>> 0) & 255) << 0);
            this.index = (bArr[4] >>> 0) & 255;
            if (i == 15) {
                this.f509pi = (((bArr[5] >>> 0) & 255) << 8) | (((bArr[6] >>> 0) & 255) << 0);
                this.f510ps = new byte[8];
                System.arraycopy(bArr, 7, this.f510ps, 0, 8);
            }
            return true;
        }
        Log.e("AskRadioEachPresetInfo", "Invalid data size. Expects 5 or 15, but " + bArr.length + " is given");
        return false;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.band = parcel.readInt();
        this.presetIndex = parcel.readInt();
        this.freq = parcel.readInt();
        this.index = parcel.readInt();
        this.f509pi = parcel.readInt();
        this.f510ps = parcel.createByteArray();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskRadioEachPresetInfo(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_RADIO_EACH_PRESET_INFO.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("band=");
        stringBuffer.append("0x" + Integer.toHexString(this.band));
        stringBuffer.append("(" + Band.valueToString(this.band) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("presetIndex=");
        stringBuffer.append("0x" + Integer.toHexString(this.presetIndex));
        stringBuffer.append(", ");
        stringBuffer.append("freq=");
        stringBuffer.append("0x" + Integer.toHexString(this.freq));
        stringBuffer.append(", ");
        stringBuffer.append("index=");
        stringBuffer.append("0x" + Integer.toHexString(this.index));
        stringBuffer.append(", ");
        stringBuffer.append("pi=");
        stringBuffer.append("0x" + Integer.toHexString(this.f509pi));
        stringBuffer.append(", ");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskRadioEachPresetInfo askRadioEachPresetInfo = (AskRadioEachPresetInfo) iVIMessage;
            if (askRadioEachPresetInfo.band >= 0) {
                this.band = askRadioEachPresetInfo.band;
            }
            if (askRadioEachPresetInfo.presetIndex >= 0) {
                this.presetIndex = askRadioEachPresetInfo.presetIndex;
            }
            if (askRadioEachPresetInfo.freq >= 0) {
                this.freq = askRadioEachPresetInfo.freq;
            }
            if (askRadioEachPresetInfo.index >= 0) {
                this.index = askRadioEachPresetInfo.index;
            }
            if (askRadioEachPresetInfo.f509pi >= 0) {
                this.f509pi = askRadioEachPresetInfo.f509pi;
            }
            if (askRadioEachPresetInfo.f510ps != null) {
                if (askRadioEachPresetInfo.f510ps.length != 8) {
                    throw new IllegalArgumentException("Given message has invalid arg ps. Expected size is 8, but " + askRadioEachPresetInfo.f510ps.length + " is given");
                }
                this.f510ps = (byte[]) askRadioEachPresetInfo.f510ps.clone();
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.band);
        parcel.writeInt(this.presetIndex);
        parcel.writeInt(this.freq);
        parcel.writeInt(this.index);
        parcel.writeInt(this.f509pi);
        parcel.writeByteArray(this.f510ps);
    }
}
