package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class FmQualityWeightSetResponse extends IVIMessage {
    public byte[] data;

    public byte[] compose() {
        byte[] bArr = new byte[30];
        if (this.data != null) {
            System.arraycopy(this.data, 0, bArr, 0, 30);
        }
        return bArr;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.FM_QUALITY_WEIGHT_SET_RESPONSE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.data = null;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 30) {
            Log.e("FmQualityWeightSetResponse", "Invalid data size. Expects 30, but " + bArr.length + " is given");
            return false;
        }
        this.data = new byte[30];
        System.arraycopy(bArr, 0, this.data, 0, 30);
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.data = parcel.createByteArray();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<FmQualityWeightSetResponse(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.FM_QUALITY_WEIGHT_SET_RESPONSE.getID()));
        stringBuffer.append("): ");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            FmQualityWeightSetResponse fmQualityWeightSetResponse = (FmQualityWeightSetResponse) iVIMessage;
            if (fmQualityWeightSetResponse.data != null) {
                if (fmQualityWeightSetResponse.data.length != 30) {
                    throw new IllegalArgumentException("Given message has invalid arg data. Expected size is 30, but " + fmQualityWeightSetResponse.data.length + " is given");
                }
                this.data = (byte[]) fmQualityWeightSetResponse.data.clone();
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByteArray(this.data);
    }
}
