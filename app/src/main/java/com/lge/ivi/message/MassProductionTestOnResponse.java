package com.lge.ivi.message;

import android.os.Parcel;
import android.util.Log;
import com.lge.ivi.IVIMessage;
import com.lge.ivi.eIVIMessage;

public final class MassProductionTestOnResponse extends IVIMessage {

    /* renamed from: on */
    public int f665on = -1;

    /* renamed from: com.lge.ivi.message.MassProductionTestOnResponse$On */
    public static final class  C0169On {
        public static final int OFF = 0;

        /* renamed from: ON */
        public static final int f666ON = 1;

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
        return new byte[]{(byte) (this.f665on & 255)};
    }

    /* renamed from: id */
    public int getMessageID() {
        return eIVIMessage.MASS_PRODUCTION_TEST_ON_RESPONSE.getID();
    }

    public boolean isCan() {
        return false;
    }

    public void loadDefaults() {
        this.f665on = 0;
    }

    public boolean parse(byte[] bArr, int i) {
        if (i != 1) {
            Log.e("MassProductionTestOnResponse", "Invalid data size. Expects 1, but " + bArr.length + " is given");
            return false;
        }
        this.f665on = (bArr[0] >>> 0) & 255;
        return true;
    }

    /* access modifiers changed from: protected */
    public void readParcel(Parcel parcel) {
        this.f665on = parcel.readInt();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<MassProductionTestOnResponse(");
        stringBuffer.append("0x" + Integer.toHexString(eIVIMessage.MASS_PRODUCTION_TEST_ON_RESPONSE.getID()));
        stringBuffer.append("): ");
        stringBuffer.append("on=");
        stringBuffer.append("0x" + Integer.toHexString(this.f665on));
        stringBuffer.append("(" + C0169On.valueToString(this.f665on) + ")");
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public IVIMessage update(IVIMessage iVIMessage) {
        if (iVIMessage != null) {
            MassProductionTestOnResponse massProductionTestOnResponse = (MassProductionTestOnResponse) iVIMessage;
            if (massProductionTestOnResponse.f665on >= 0) {
                this.f665on = massProductionTestOnResponse.f665on;
            }
        }
        return this;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f665on);
    }
}
