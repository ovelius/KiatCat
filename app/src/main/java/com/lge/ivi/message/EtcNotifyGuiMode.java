package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class EtcNotifyGuiMode extends IVIMessage {
    public int guiMode = -1;

    public byte[] compose() {
        return new byte[]{(byte) (this.guiMode & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ETC_NOTIFY_GUI_MODE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.guiMode = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("EtcNotifyGuiMode", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.guiMode = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.guiMode = parcel.readInt();
    }

    public EtcNotifyGuiMode setGuiMode(int i) {
        this.guiMode = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<EtcNotifyGuiMode(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ETC_NOTIFY_GUI_MODE.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("guiMode=");
        stringBuffer.append("0x" + Integer.toHexString(this.guiMode));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            EtcNotifyGuiMode etcNotifyGuiMode = (EtcNotifyGuiMode) iVIMessage;
            if (etcNotifyGuiMode.guiMode >= 0) {
                this.guiMode = etcNotifyGuiMode.guiMode;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.guiMode);
    }
}
