package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class DabFmLinkingStatus extends IVIMessage {
    public int linking = -1;

    public static final class Linking {
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f589ON = 1;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.linking & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.DAB_FM_LINKING_STATUS.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.linking = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("DabFmLinkingStatus", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.linking = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.linking = parcel.readInt();
    }

    public DabFmLinkingStatus setLinking(int i) {
        this.linking = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<DabFmLinkingStatus(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.DAB_FM_LINKING_STATUS.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("linking=");
        stringBuffer.append("0x" + Integer.toHexString(this.linking));
        stringBuffer.append("(" + Linking.valueToString(this.linking) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            DabFmLinkingStatus dabFmLinkingStatus = (DabFmLinkingStatus) iVIMessage;
            if (dabFmLinkingStatus.linking >= 0) {
                this.linking = dabFmLinkingStatus.linking;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.linking);
    }
}
