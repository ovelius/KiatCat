package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskCpuData extends IVIMessage {
    public int[] cpuData;

    public byte[] compose() {
        int i = 0;
        byte[] bArr = new byte[10];
        if (this.cpuData != null && this.cpuData.length == 10) {
            int i2 = 0;
            while (i2 < this.cpuData.length) {
                bArr[i] = (byte) ((this.cpuData[i2] >>> 0) & 255);
                i2++;
                i++;
            }
        }
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_CPU_DATA.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.cpuData = null;
    }

    public boolean parse(byte[] bArr, int i) {
        int i2 = 0;
        if (i != 10) {
            Log.e("AskCpuData", "Invalid data size. Expects 10, but " + bArr.length + " is given");
            return false;
        }
        this.cpuData = new int[10];
        int i3 = 0;
        while (i3 < this.cpuData.length) {
            this.cpuData[i3] = (bArr[i2] >>> 0) & 255;
            i3++;
            i2++;
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.cpuData = parcel.createIntArray();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskCpuData(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_CPU_DATA.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("cpuData=");
        for (int hexString : this.cpuData) {
            stringBuffer.append("0x" + Integer.toHexString(hexString) + ", ");
        }
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskCpuData askCpuData = (AskCpuData) iVIMessage;
            if (askCpuData.cpuData != null) {
                if (askCpuData.cpuData.length != 10) {
                    throw new IllegalArgumentException("Given message has invalid arg cpuData. Expected size is 10, but " + askCpuData.cpuData.length + " is given");
                }
                this.cpuData = (int[]) askCpuData.cpuData.clone();
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeIntArray(this.cpuData);
    }
}
