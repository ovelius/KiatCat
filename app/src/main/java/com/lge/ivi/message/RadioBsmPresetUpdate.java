package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class RadioBsmPresetUpdate extends IVIMessage {
    public int band = -1;
    public int[] presetFreqList;
    public int selectedPreset = -1;

    public static final class Band {

        /* renamed from: AM */
        public static final int f673AM = 3;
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
        int i = 0;
        byte[] bArr = new byte[26];
        bArr[0] = (byte) (this.band & 255);
        if (this.presetFreqList != null && this.presetFreqList.length == 12) {
            int i2 = 1;
            while (i < this.presetFreqList.length) {
                bArr[i2] = (byte) ((this.presetFreqList[i] >>> 8) & 255);
                bArr[i2 + 1] = (byte) ((this.presetFreqList[i] >>> 0) & 255);
                i++;
                i2 += 2;
            }
        }
        bArr[25] = (byte) (this.selectedPreset & 255);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.RADIO_BSM_PRESET_UPDATE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.band = 0;
        this.presetFreqList = null;
        this.selectedPreset = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 26) {
            Log.e("RadioBsmPresetUpdate", "Invalid data size. Expects 26, but " + bArr.length + " is given");
            return false;
        }
        this.band = (bArr[0] >>> 0) & 255;
        this.presetFreqList = new int[12];
        int i2 = 0;
        int i3 = 1;
        while (i2 < this.presetFreqList.length) {
            this.presetFreqList[i2] = (((bArr[i3] >>> 0) & 255) << 8) | (((bArr[i3 + 1] >>> 0) & 255) << 0);
            i2++;
            i3 += 2;
        }
        this.selectedPreset = (bArr[25] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.band = parcel.readInt();
        this.presetFreqList = parcel.createIntArray();
        this.selectedPreset = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<RadioBsmPresetUpdate(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.RADIO_BSM_PRESET_UPDATE.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("band=");
        stringBuffer.append("0x" + Integer.toHexString(this.band));
        stringBuffer.append("(" + Band.valueToString(this.band) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("presetFreqList=");
        for (int hexString : this.presetFreqList) {
            stringBuffer.append("0x" + Integer.toHexString(hexString) + ", ");
        }
        stringBuffer.append("selectedPreset=");
        stringBuffer.append("0x" + Integer.toHexString(this.selectedPreset));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            RadioBsmPresetUpdate radioBsmPresetUpdate = (RadioBsmPresetUpdate) iVIMessage;
            if (radioBsmPresetUpdate.band >= 0) {
                this.band = radioBsmPresetUpdate.band;
            }
            if (radioBsmPresetUpdate.presetFreqList != null) {
                if (radioBsmPresetUpdate.presetFreqList.length != 12) {
                    throw new IllegalArgumentException("Given message has invalid arg presetFreqList. Expected size is 12, but " + radioBsmPresetUpdate.presetFreqList.length + " is given");
                }
                this.presetFreqList = (int[]) radioBsmPresetUpdate.presetFreqList.clone();
            }
            if (radioBsmPresetUpdate.selectedPreset >= 0) {
                this.selectedPreset = radioBsmPresetUpdate.selectedPreset;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.band);
        parcel.writeIntArray(this.presetFreqList);
        parcel.writeInt(this.selectedPreset);
    }
}
