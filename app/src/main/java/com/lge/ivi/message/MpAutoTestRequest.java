package com.lge.ivi.message;

import android.os.Parcel;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;
import java.util.Arrays;

public final class MpAutoTestRequest extends IVIMessage {
    public byte[] data;

    public byte[] compose() {
        return this.data;
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.MP_AUTO_TEST_REQUEST.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.data = null;
    }

    public boolean parse(byte[] bArr, int i) {
        this.data = (byte[]) bArr.clone();
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.data = parcel.createByteArray();
    }

    public MpAutoTestRequest setData(byte[] bArr) {
        this.data = (byte[]) bArr.clone();
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<MpAutoTestRequest(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.MP_AUTO_TEST_REQUEST.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("data=" + Arrays.toString(this.data));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            MpAutoTestRequest mpAutoTestRequest = (MpAutoTestRequest) iVIMessage;
            if (mpAutoTestRequest.data != null) {
                this.data = (byte[]) mpAutoTestRequest.data.clone();
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByteArray(this.data);
    }
}
