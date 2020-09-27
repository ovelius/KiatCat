package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class EtcRrcDisableControl extends IVIMessage {
    public int flag = -1;

    public static final class Flag {
        public static final int DISABLE = 1;
        public static final int ENABLE = 0;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "ENABLE";
                case 1:
                    return "DISABLE";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.flag & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ETC_RRC_DISABLE_CONTROL.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.flag = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("EtcRrcDisableControl", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.flag = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.flag = parcel.readInt();
    }

    public EtcRrcDisableControl setFlag(int i) {
        this.flag = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<EtcRrcDisableControl(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ETC_RRC_DISABLE_CONTROL.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("flag=");
        stringBuffer.append("0x" + Integer.toHexString(this.flag));
        stringBuffer.append("(" + Flag.valueToString(this.flag) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            EtcRrcDisableControl etcRrcDisableControl = (EtcRrcDisableControl) iVIMessage;
            if (etcRrcDisableControl.flag >= 0) {
                this.flag = etcRrcDisableControl.flag;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.flag);
    }
}
