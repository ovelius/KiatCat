package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class AskRdsOption extends IVIMessage {
    public int option = -1;

    public byte[] compose() {
        return new byte[]{(byte) (this.option & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ASK_RDS_OPTION.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.option = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("AskRdsOption", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.option = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.option = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<AskRdsOption(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ASK_RDS_OPTION.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("option=");
        stringBuffer.append("0x" + Integer.toHexString(this.option));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            AskRdsOption askRdsOption = (AskRdsOption) iVIMessage;
            if (askRdsOption.option >= 0) {
                this.option = askRdsOption.option;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.option);
    }
}
