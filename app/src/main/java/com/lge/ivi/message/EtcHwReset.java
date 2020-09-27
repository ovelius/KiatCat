package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.app.MetaInfo;
import com.lge.ivi.eIVIMessage;

public final class EtcHwReset extends IVIMessage {

    /* renamed from: hw */
    public int f638hw = -1;
    public int resetTime = -1;

    /* renamed from: com.lge.ivi.message.EtcHwReset$Hw */
    public static final class C0164Hw {
        public static final int ALL = 0;

        /* renamed from: CD */
        public static final int f639CD = 4;
        public static final int CPU = 1;
        public static final int DAB = 3;
        public static final int DSP = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "ALL";
                case 1:
                    return "CPU";
                case 2:
                    return "DSP";
                case 3:
                    return "DAB";
                case 4:
                    return MetaInfo.EXTRA_APP_MEDIA_TYPE_CD;
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.f638hw & 255), (byte) (this.resetTime & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ETC_HW_RESET.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.f638hw = 0;
        this.resetTime = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 2) {
            Log.e("EtcHwReset", "Invalid data size. Expects 2, but " + bArr.length + " is given");
            return false;
        }
        this.f638hw = (bArr[0] >>> 0) & 255;
        this.resetTime = (bArr[1] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.f638hw = parcel.readInt();
        this.resetTime = parcel.readInt();
    }

    public EtcHwReset setHw(int i) {
        this.f638hw = i;
        return this;
    }

    public EtcHwReset setResetTime(int i) {
        this.resetTime = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<EtcHwReset(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ETC_HW_RESET.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("hw=");
        stringBuffer.append("0x" + Integer.toHexString(this.f638hw));
        stringBuffer.append("(" + C0164Hw.valueToString(this.f638hw) + ")");
        stringBuffer.append(", ");
        stringBuffer.append("resetTime=");
        stringBuffer.append("0x" + Integer.toHexString(this.resetTime));
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            EtcHwReset etcHwReset = (EtcHwReset) iVIMessage;
            if (etcHwReset.f638hw >= 0) {
                this.f638hw = etcHwReset.f638hw;
            }
            if (etcHwReset.resetTime >= 0) {
                this.resetTime = etcHwReset.resetTime;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f638hw);
        parcel.writeInt(this.resetTime);
    }
}
