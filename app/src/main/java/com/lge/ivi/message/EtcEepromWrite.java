package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class EtcEepromWrite extends IVIMessage {
    public byte[] data;

    public byte[] compose() {
        byte[] bArr = new byte[5];
        if (this.data != null) {
            System.arraycopy(this.data, 0, bArr, 0, 5);
        }
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ETC_EEPROM_WRITE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.data = null;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 5) {
            Log.e("EtcEepromWrite", "Invalid data size. Expects 5, but " + bArr.length + " is given");
            return false;
        }
        this.data = new byte[5];
        System.arraycopy(bArr, 0, this.data, 0, 5);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.data = parcel.createByteArray();
    }

    public EtcEepromWrite setData(byte[] bArr) {
        if (bArr.length != 5) {
            throw new IllegalArgumentException("Length of given arg for data is invalid. Expected 5, given " + bArr.length);
        }
        this.data = (byte[]) bArr.clone();
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<EtcEepromWrite(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ETC_EEPROM_WRITE.getID()));
        stringBuffer.append("): ");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            EtcEepromWrite etcEepromWrite = (EtcEepromWrite) iVIMessage;
            if (etcEepromWrite.data != null) {
                if (etcEepromWrite.data.length != 5) {
                    throw new IllegalArgumentException("Given message has invalid arg data. Expected size is 5, but " + etcEepromWrite.data.length + " is given");
                }
                this.data = (byte[]) etcEepromWrite.data.clone();
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByteArray(this.data);
    }
}
