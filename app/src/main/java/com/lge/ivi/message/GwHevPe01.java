package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class GwHevPe01 extends IVIMessage {
    public int crHcuFuelEcoMpg = -1;

    public byte[] compose() {
        byte[] bArr = new byte[8];
        bArr[7] = (byte) (this.crHcuFuelEcoMpg & 255);
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.GW_HEV_PE_01.getID();
    }

    public boolean isCan() {
        return true;
    }

    public void loadDefaults() {
        this.crHcuFuelEcoMpg = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 8) {
            Log.e("GwHevPe01", "Invalid data size. Expects 8, but " + bArr.length + " is given");
            return false;
        }
        this.crHcuFuelEcoMpg = (bArr[7] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.crHcuFuelEcoMpg = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<GwHevPe01(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.GW_HEV_PE_01.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("crHcuFuelEcoMpg=");
        stringBuffer.append("0x" + Integer.toHexString(this.crHcuFuelEcoMpg));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            GwHevPe01 gwHevPe01 = (GwHevPe01) iVIMessage;
            if (gwHevPe01.crHcuFuelEcoMpg >= 0) {
                this.crHcuFuelEcoMpg = gwHevPe01.crHcuFuelEcoMpg;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.crHcuFuelEcoMpg);
    }
}
