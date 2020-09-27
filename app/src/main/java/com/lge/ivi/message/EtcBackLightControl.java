package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class EtcBackLightControl extends IVIMessage {

    /* renamed from: on */
    public int f634on = -1;

    /* renamed from: com.lge.ivi.message.EtcBackLightControl$On */
    public static final class C0163On {
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f635ON = 1;
        public static final int ON_BY_REAR_GEAR = 2;

        public static String valueToString(int i) {
            switch (i) {
                case 0:
                    return "OFF";
                case 1:
                    return "ON";
                case 2:
                    return "ON_BY_REAR_GEAR";
                default:
                    return "0x" + Integer.toHexString(i);
            }
        }
    }

    public byte[] compose() {
        return new byte[]{(byte) (this.f634on & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.ETC_BACK_LIGHT_CONTROL.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.f634on = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("EtcBackLightControl", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.f634on = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.f634on = parcel.readInt();
    }

    public EtcBackLightControl setOn(int i) {
        this.f634on = i;
        return this;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<EtcBackLightControl(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.ETC_BACK_LIGHT_CONTROL.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("on=");
        stringBuffer.append("0x" + Integer.toHexString(this.f634on));
        stringBuffer.append("(" + C0163On.valueToString(this.f634on) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            EtcBackLightControl etcBackLightControl = (EtcBackLightControl) iVIMessage;
            if (etcBackLightControl.f634on >= 0) {
                this.f634on = etcBackLightControl.f634on;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f634on);
    }
}
