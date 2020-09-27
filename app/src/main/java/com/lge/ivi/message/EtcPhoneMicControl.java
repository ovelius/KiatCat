package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class EtcPhoneMicControl extends IVIMessage {

    /* renamed from: on */
    public int f642on = -1;

    /* renamed from: com.lge.ivi.message.EtcPhoneMicControl$On */
    public static final class C0166On {
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f643ON = 1;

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
        return new byte[]{(byte) (this.f642on & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ETC_PHONE_MIC_CONTROL.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.f642on = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("EtcPhoneMicControl", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.f642on = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.f642on = parcel.readInt();
    }

    public EtcPhoneMicControl setOn(int i) {
        this.f642on = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<EtcPhoneMicControl(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ETC_PHONE_MIC_CONTROL.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("on=");
        stringBuffer.append("0x" + Integer.toHexString(this.f642on));
        stringBuffer.append("(" + C0166On.valueToString(this.f642on) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            EtcPhoneMicControl etcPhoneMicControl = (EtcPhoneMicControl) iVIMessage;
            if (etcPhoneMicControl.f642on >= 0) {
                this.f642on = etcPhoneMicControl.f642on;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f642on);
    }
}
