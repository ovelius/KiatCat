package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class EtcCdIndicator extends IVIMessage {
    public int cdIndicator = -1;

    public static final class CdIndicator {
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f637ON = 1;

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
        return new byte[]{(byte) (this.cdIndicator & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ETC_CD_INDICATOR.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.cdIndicator = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("EtcCdIndicator", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.cdIndicator = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.cdIndicator = parcel.readInt();
    }

    public EtcCdIndicator setCdIndicator(int i) {
        this.cdIndicator = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<EtcCdIndicator(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ETC_CD_INDICATOR.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("cdIndicator=");
        stringBuffer.append("0x" + Integer.toHexString(this.cdIndicator));
        stringBuffer.append("(" + CdIndicator.valueToString(this.cdIndicator) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            EtcCdIndicator etcCdIndicator = (EtcCdIndicator) iVIMessage;
            if (etcCdIndicator.cdIndicator >= 0) {
                this.cdIndicator = etcCdIndicator.cdIndicator;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.cdIndicator);
    }
}
