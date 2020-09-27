package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskPreset extends IVIMessage {
    public int[] amPresetFreqList;
    public int[] fmPresetAfIndexList;
    public int[] fmPresetFreqList;

    public byte[] compose() {
        int i = 0;
        byte[] bArr = new byte[100];
        if (this.fmPresetFreqList != null && this.fmPresetFreqList.length == 20) {
            int i2 = 0;
            int i3 = 0;
            while (i3 < this.fmPresetFreqList.length) {
                bArr[i2] = (byte) ((this.fmPresetFreqList[i3] >>> 8) & 255);
                bArr[i2 + 1] = (byte) ((this.fmPresetFreqList[i3] >>> 0) & 255);
                i3++;
                i2 += 2;
            }
        }
        if (this.fmPresetAfIndexList != null && this.fmPresetAfIndexList.length == 20) {
            int i4 = 40;
            int i5 = 0;
            while (i5 < this.fmPresetAfIndexList.length) {
                bArr[i4] = (byte) ((this.fmPresetAfIndexList[i5] >>> 0) & 255);
                i5++;
                i4++;
            }
        }
        if (this.amPresetFreqList != null && this.amPresetFreqList.length == 20) {
            int i6 = 60;
            while (i < this.amPresetFreqList.length) {
                bArr[i6] = (byte) ((this.amPresetFreqList[i] >>> 8) & 255);
                bArr[i6 + 1] = (byte) ((this.amPresetFreqList[i] >>> 0) & 255);
                i++;
                i6 += 2;
            }
        }
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_PRESET.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.fmPresetFreqList = null;
        this.fmPresetAfIndexList = null;
        this.amPresetFreqList = null;
    }

    public boolean parse(byte[] bArr, int i) {
        int i2 = 0;
        if (i != 100) {
            Log.e("AskPreset", "Invalid data size. Expects 100, but " + bArr.length + " is given");
            return false;
        }
        this.fmPresetFreqList = new int[20];
        int i3 = 0;
        int i4 = 0;
        while (i4 < this.fmPresetFreqList.length) {
            this.fmPresetFreqList[i4] = (((bArr[i3] >>> 0) & 255) << 8) | (((bArr[i3 + 1] >>> 0) & 255) << 0);
            i4++;
            i3 += 2;
        }
        this.fmPresetAfIndexList = new int[20];
        int i5 = 40;
        int i6 = 0;
        while (i6 < this.fmPresetAfIndexList.length) {
            this.fmPresetAfIndexList[i6] = (bArr[i5] >>> 0) & 255;
            i6++;
            i5++;
        }
        this.amPresetFreqList = new int[20];
        int i7 = 60;
        while (i2 < this.amPresetFreqList.length) {
            this.amPresetFreqList[i2] = (((bArr[i7] >>> 0) & 255) << 8) | (((bArr[i7 + 1] >>> 0) & 255) << 0);
            i2++;
            i7 += 2;
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.fmPresetFreqList = parcel.createIntArray();
        this.fmPresetAfIndexList = parcel.createIntArray();
        this.amPresetFreqList = parcel.createIntArray();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskPreset(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_PRESET.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("fmPresetFreqList=");
        for (int hexString : this.fmPresetFreqList) {
            stringBuffer.append("0x" + Integer.toHexString(hexString) + ", ");
        }
        stringBuffer.append("fmPresetAfIndexList=");
        for (int hexString2 : this.fmPresetAfIndexList) {
            stringBuffer.append("0x" + Integer.toHexString(hexString2) + ", ");
        }
        stringBuffer.append("amPresetFreqList=");
        for (int hexString3 : this.amPresetFreqList) {
            stringBuffer.append("0x" + Integer.toHexString(hexString3) + ", ");
        }
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskPreset askPreset = (AskPreset) iVIMessage;
            if (askPreset.fmPresetFreqList != null) {
                if (askPreset.fmPresetFreqList.length != 20) {
                    throw new IllegalArgumentException("Given message has invalid arg fmPresetFreqList. Expected size is 20, but " + askPreset.fmPresetFreqList.length + " is given");
                }
                this.fmPresetFreqList = (int[]) askPreset.fmPresetFreqList.clone();
            }
            if (askPreset.fmPresetAfIndexList != null) {
                if (askPreset.fmPresetAfIndexList.length != 20) {
                    throw new IllegalArgumentException("Given message has invalid arg fmPresetAfIndexList. Expected size is 20, but " + askPreset.fmPresetAfIndexList.length + " is given");
                }
                this.fmPresetAfIndexList = (int[]) askPreset.fmPresetAfIndexList.clone();
            }
            if (askPreset.amPresetFreqList != null) {
                if (askPreset.amPresetFreqList.length != 20) {
                    throw new IllegalArgumentException("Given message has invalid arg amPresetFreqList. Expected size is 20, but " + askPreset.amPresetFreqList.length + " is given");
                }
                this.amPresetFreqList = (int[]) askPreset.amPresetFreqList.clone();
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeIntArray(this.fmPresetFreqList);
        parcel.writeIntArray(this.fmPresetAfIndexList);
        parcel.writeIntArray(this.amPresetFreqList);
    }
}
